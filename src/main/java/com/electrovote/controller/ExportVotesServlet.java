package com.electrovote.controller;

import com.electrovote.model.VoteRecord;
import com.electrovote.service.VoteService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Servlet implementation class ExportVoteServlet
 */
@WebServlet("/export-votes")
public class ExportVotesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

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

		VoteService svc = (VoteService) getServletContext().getAttribute("voteService");
		if (svc == null) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Service available");
			return;
		}

		List<VoteRecord> records = svc.getVoteRecords();

		// CSV response headers
		response.setContentType("text/csv; charset=UTF-8");
		String filename = "electrovote_vote.csv";
		response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");

		PrintWriter out = response.getWriter();

		// header row
		out.println("id,userId,anonToken,candidateId,timestamp,ipAddress");

		DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

		for (VoteRecord vr : records) {
			String userId = vr.getUserId() == null ? "" : vr.getUserId().toString();
			String anon = vr.getAnonToken() == null ? "" : vr.getAnonToken();
			String candidateId = Integer.toString(vr.getCandidataId());
			String ts = vr.getTimestamp() == null ? "" : vr.getTimestamp().format(fmt);
			String ip = vr.getIpAddress() == null ? "" : vr.getIpAddress();

			// escape double-quotes in fields (very simple)
			userId = userId.replace("\"", "\"");
			anon = anon.replace("\"", "\"");
			ip = ip.replace("\"", "\"");

			String row = String.format("%d,%s,\"%s\",%s,%s,\"%s\"", vr.getId(), userId, anon, candidateId, ts, ip);
			out.println(row);
		}

		out.flush();
		out.close();

	}

}
