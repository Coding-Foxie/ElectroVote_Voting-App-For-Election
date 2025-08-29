package com.electrovote.controller;

import com.electrovote.model.Candidate;
import com.electrovote.service.VoteServiceJDBC;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/results")
public class ResultsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private VoteServiceJDBC voteService;

    @Override
    public void init() throws ServletException {
        voteService = new VoteServiceJDBC();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Candidate> candidates = voteService.getAllCandidates();
        int totalVotes = voteService.getTotalVotes();

        request.setAttribute("candidates", candidates);
        request.setAttribute("totalVotes", totalVotes);
        request.getRequestDispatcher("/results.jsp").forward(request, response);
    }
}
