<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String loginError = (String) session.getAttribute("loginError");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>ElectraVote — Admin Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <style>
        /* small inline styling for demo */
        .login-box { max-width:360px; margin:4rem auto; padding:2rem; border:1px solid #eee; border-radius:8px; }
        .error { color:#b71c1c; margin-bottom:1rem; }
        label, input { display:block; width:100%; }
        input { padding:0.5rem; margin-bottom:0.75rem; border-radius:4px; border:1px solid #ccc; }
        button { background:#0B6DFF; color:#fff; padding:0.6rem 1rem; border:none; border-radius:6px; cursor:pointer; }
    </style>
</head>
<body>
    <div class="login-box">
        <h2>Admin Login</h2>

        <% if (loginError != null) { %>
            <div class="error"><%= loginError %></div>
            <% session.removeAttribute("loginError"); %>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="email">Email</label>
            <input id="email" name="email" type="email" required autofocus />

            <label for="password">Password</label>
            <input id="password" name="password" type="password" required />

            <button type="submit">Login</button>
        </form>

        <p style="margin-top:1rem;"><a href="${pageContext.request.contextPath}/vote.jsp">Back to Vote</a></p>
    </div>
    
    <script src="${pageContext.request.contextPath}/js/login.js"></script>
</body>
</html>
