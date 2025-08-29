package com.electrovote.controller;

import com.electrovote.model.Candidate;
import com.electrovote.service.CandidateServiceJDBC;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

/**
 * Admin candidate management: list, add, remove candidates using JDBC.
 */
@WebServlet("/candidates")
public class CandidateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CandidateServiceJDBC candidateService;

    @Override
    public void init() throws ServletException {
        candidateService = new CandidateServiceJDBC();
    }

    // Simple admin guard
    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session != null && "admin".equals(session.getAttribute("userRole"));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        List<Candidate> candidates = candidateService.getAllCandidates();
        request.setAttribute("candidates", candidates);
        request.getRequestDispatcher("/candidates.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String name = request.getParameter("name");
            String party = request.getParameter("party");
            String description = request.getParameter("description");
            String photoPath = request.getParameter("photoPath");

            if (name == null || name.trim().isEmpty()) {
                request.getSession().setAttribute("candidateError", "Name is required.");
                response.sendRedirect(request.getContextPath() + "/candidates");
                return;
            }

            candidateService.addCandidate(
                    new Candidate(0, name.trim(),
                            party == null ? "" : party.trim(),
                            description == null ? "" : description.trim(),
                            photoPath == null ? "" : photoPath.trim(),
                            0)
            );

        } else if ("remove".equals(action)) {
            String idStr = request.getParameter("id");
            try {
                int id = Integer.parseInt(idStr);
                candidateService.removeCandidate(id);
            } catch (NumberFormatException ignored) {
            }
        }

        response.sendRedirect(request.getContextPath() + "/candidates");
    }
}
