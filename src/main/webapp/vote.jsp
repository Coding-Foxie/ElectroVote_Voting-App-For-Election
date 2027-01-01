<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="com.electrovote.service.VoteServiceJDBC, com.electrovote.model.Candidate, java.util.List" %>
<%
    // Get VoteServiceJDBC
    VoteServiceJDBC voteService = (VoteServiceJDBC) application.getAttribute("voteService");
    if (voteService == null) {
        voteService = new VoteServiceJDBC();
        application.setAttribute("voteService", voteService);
    }

    // Load candidates from DB
    List<Candidate> candidates = voteService.getAllCandidates();

    // Check voter session
    String voter = (String) session.getAttribute("voterUsername");
    if (voter == null) {
        response.sendRedirect("voterLogin.jsp");
        return;
    }

    // Vote error
    String voteError = (String) session.getAttribute("voteError");

    // Check if voter has already voted
    boolean hasVoted = voteService.hasVoted(voter);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>ElectraVote — Cast Your Vote</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
<style>
/* quick demo styles */
body { font-family: Arial, sans-serif; padding: 1rem; }
header { display: flex; justify-content: space-between; align-items: center; }
.candidates { display: flex; gap: 1rem; flex-wrap: wrap; margin-top: 1rem; }
.card { border: 1px solid #e6e6e6; padding: 1rem; width: 240px; border-radius: 8px; box-shadow: 0 1px 4px rgba(0,0,0,0.03); }
.card img { width: 100%; height: 120px; object-fit: cover; border-radius: 6px; background: #f5f5f5; }
.vote-btn { background: #0B6DFF; color: white; padding: 0.5rem 0.9rem; border: none; border-radius: 6px; cursor: pointer; }
.error { color: #b71c1c; margin-top: 1rem; }
</style>
</head>
<body>
<header>
    <h1>ElectraVote</h1>
    <nav>
        <a href="${pageContext.request.contextPath}/results">Results</a>
    </nav>
</header>

<main>
    <% if (voteError != null) { %>
        <div class="error"><%= voteError %></div>
        <% session.removeAttribute("voteError"); %>
    <% } %>

    <div class="candidates">
        <% if (candidates.isEmpty()) { %>
            <p>No candidates available right now.</p>
        <% } else {
            for (Candidate c : candidates) {
                String photo = (c.getPhotoPath() == null || c.getPhotoPath().trim().isEmpty())
                               ? (request.getContextPath() + "/assets/images/default.png")
                               : (request.getContextPath() + c.getPhotoPath());
        %>
        <div class="card">
            <img src="<%= photo %>" alt="<%= c.getName() %>">
            <h3><%= c.getName() %></h3>
            <p><em><%= c.getParty() %></em></p>
            <p><%= c.getDescription() != null ? c.getDescription() : "" %></p>

            <form action="${pageContext.request.contextPath}/vote" method="post">
                <input type="hidden" name="candidateId" value="<%= c.getId() %>" />
                <button type="submit" class="vote-btn" <%= hasVoted ? "disabled" : "" %>>
                    Vote
                </button>
            </form>
        </div>
        <%  } // end for
        } // end else %>
    </div>
</main>
</body>
</html>
