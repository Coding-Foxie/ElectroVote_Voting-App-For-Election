<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ElectraVote — Voter Login</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/style.css">
<style>
/* Optional inline styling for demo */
body {
	font-family: Arial, sans-serif;
	padding: 2rem;
}

.login-box {
	max-width: 360px;
	margin: 4rem auto;
	padding: 2rem;
	border: 1px solid #eee;
	border-radius: 8px;
}

label, input {
	display: block;
	width: 100%;
	margin-bottom: 0.5rem;
}

input {
	padding: 0.5rem;
	border-radius: 4px;
	border: 1px solid #ccc;
}

button {
	background: #0B6DFF;
	color: #fff;
	padding: 0.5rem 1rem;
	border: none;
	border-radius: 6px;
	cursor: pointer;
}
</style>
</head>
<body>
	<div class="login-box">
		<h2>Voter Login</h2>
		<form method="post" action="voterLogin.jsp">
			<label for="username">Username:</label> <input type="text"
				id="username" name="username" required />
			<button type="submit">Login</button>
		</form>

	</div>

	<script src="${pageContext.request.contextPath}/js/voterLogin.js"></script>
</body>
</html>
