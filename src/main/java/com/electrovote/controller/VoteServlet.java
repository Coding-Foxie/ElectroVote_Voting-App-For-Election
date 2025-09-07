package com.electrovote.controller;

import com.electrovote.service.VoteServiceJDBC;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.UUID;


/**
 * Vote page servlet: shows candidates to voter.
 */
@WebServlet("/vote")
public class VoteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String ANON_COOKIE_NAME = "EV_ANON";

    private VoteServiceJDBC voteService;

    @Override
    public void init() throws ServletException {
        voteService = new VoteServiceJDBC();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String candidateIdStr = request.getParameter("candidateId");
        HttpSession session = request.getSession();

        if (candidateIdStr == null) {
            session.setAttribute("voteError", "No candidate selected.");
            response.sendRedirect(request.getContextPath() + "/vote.jsp");
            return;
        }

        int candidateId;
        try {
            candidateId = Integer.parseInt(candidateIdStr);
        } catch (NumberFormatException e) {
            session.setAttribute("voteError", "Invalid candidate ID.");
            response.sendRedirect(request.getContextPath() + "/vote.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId"); // logged-in user
        String anonToken = getAnonTokenFromCookies(request.getCookies());

        // Create anon token if no user and no cookie
        if (userId == null && anonToken == null) {
            anonToken = UUID.randomUUID().toString();
            Cookie cookie = new Cookie(ANON_COOKIE_NAME, anonToken);
            cookie.setHttpOnly(true);
            cookie.setMaxAge(60 * 60 * 24 * 365);
            cookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
            response.addCookie(cookie);
        }

        String ipAddress = request.getRemoteAddr();
        boolean accepted = voteService.recordVote(userId, anonToken, candidateId, ipAddress);

        if (!accepted) {
            session.setAttribute("voteError", "Vote not accepted. You may have already voted or candidate is invalid.");
            response.sendRedirect(request.getContextPath() + "/vote.jsp");
            return;
        }

        session.removeAttribute("voteError");
        response.sendRedirect(request.getContextPath() + "/results");
    }

    private String getAnonTokenFromCookies(Cookie[] cookies) {
        if (cookies == null) return null;
        for (Cookie c : cookies) {
            if (ANON_COOKIE_NAME.equals(c.getName())) return c.getValue().trim();
        }
        return null;
    }
}
