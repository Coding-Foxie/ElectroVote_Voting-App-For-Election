<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<%@ page
	import="com.electrovote.model.Candidate, com.electrovote.service.VoteService, java.util.List"%>
<%
// Candidates list is provided by CandidateServlet (request attribute)
List<Candidate> candidates = (List<Candidate>) request.getAttribute("candidates");
if (candidates == null) {
	// fallback: try to read from application context
	VoteService svc = (VoteService) application.getAttribute("voteService");
	candidates = svc != null ? svc.getAllCandidates() : java.util.Collections.emptyList();
}

String candidateError = (String) session.getAttribute("candidateError");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>ElectraVote — Manage Candidates</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/style.css">
<style>
body {
	font-family: Arial, sans-serif;
	padding: 1rem;
}

.wrap {
	max-width: 960px;
	margin: 0 auto;
}

.top {
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.grid {
	display: grid;
	grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
	gap: 1rem;
	margin-top: 1rem;
}

.card {
	border: 1px solid #e6e6e6;
	padding: 1rem;
	border-radius: 8px;
}

form.inline {
	display: inline-block;
	margin: 0;
}

.error {
	color: #b71c1c;
	margin-top: 0.5rem;
}

label, input, textarea {
	display: block;
	width: 100%;
	margin-bottom: 0.5rem;
}

input, textarea {
	padding: 0.4rem;
	border-radius: 4px;
	border: 1px solid #ccc;
}

button {
	background: #0B6DFF;
	color: #fff;
	padding: 0.4rem 0.7rem;
	border: none;
	border-radius: 6px;
	cursor: pointer;
}
</style>
</head>
<body>
	<div class="wrap">
		<div class="top">
			<h1>Manage Candidates</h1>
			<div>
				<a href="${pageContext.request.contextPath}/vote.jsp">View Vote
					Page</a> | <a href="${pageContext.request.contextPath}/logout">Logout</a>
			</div>
		</div>

		<%
		if (candidateError != null) {
		%>
		<div class="error"><%=candidateError%></div>
		<%
		session.removeAttribute("candidateError");
		%>
		<%
		}
		%>

		<section style="margin-top: 1rem;">
			<h2>Add Candidate</h2>
			<form action="${pageContext.request.contextPath}/candidates"
				method="post">
				<input type="hidden" name="action" value="add" /> <label for="name">Name</label>
				<input id="name" name="name" required /> <label for="party">Party</label>
				<input id="party" name="party" /> <label for="description">Short
					description</label>
				<textarea id="description" name="description" rows="2"></textarea>

				<label for="photoPath">Photo path (e.g.
					/assets/images/c4.png)</label> <input id="photoPath" name="photoPath" />

				<button type="submit">Add Candidate</button>
			</form>
		</section>

		<section style="margin-top: 1.5rem;">
			<h2>Existing Candidates</h2>
			<div class="grid">
				<%
				for (Candidate c : candidates) {
				%>
				<div class="card">
					<h3><%=c.getName()%></h3>
					<p>
						<em><%=c.getParty() != null ? c.getParty() : ""%></em>
					</p>
					<p><%=c.getDescription() != null ? c.getDescription() : ""%></p>
					<p>
						Votes:
						<%=c.getVotes()%></p>

					<form class="inline"
						action="${pageContext.request.contextPath}/candidates"
						method="post">
						<input type="hidden" name="action" value="remove" /> 
						<input type="hidden" name="id" value="<%=c.getId()%>" />
						<button type="submit"
							onclick="return confirm('Remove candidate &quot;<%=c.getName()%>&quot;?')">Remove</button>
					</form>
				</div>
				<%
				}
				%>
			</div>
			<!-- Export votes CSV button (admin only) -->
			<a href="${pageContext.request.contextPath}/export-votes"
				class="button" style="margin-left: 12px;">Export Votes CSV</a>

		</section>
	</div>
</body>
</html>
