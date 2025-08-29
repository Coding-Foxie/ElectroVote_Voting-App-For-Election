<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.electrovote.model.Candidate, java.util.List" %>
<%
    List<Candidate> candidates = (List<Candidate>) request.getAttribute("candidates");
    Integer totalVotes = (Integer) request.getAttribute("totalVotes");
    if (totalVotes == null) totalVotes = 0;
    if (candidates == null) candidates = java.util.Collections.emptyList();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>ElectraVote — Results</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <style>
        body { font-family: Arial, sans-serif; padding:1rem; }
        header { display:flex; justify-content:space-between; align-items:center; }
        table { border-collapse: collapse; width:100%; max-width:800px; margin-top:1rem; }
        th, td { padding:8px 10px; border:1px solid #eee; text-align:left; }
        .chart-wrap { max-width:800px; margin-top:1rem; }
    </style>
</head>
<body>
    <header>
        <h1>ElectraVote — Results</h1>
        <nav>
            <a href="${pageContext.request.contextPath}/vote.jsp">Back to Vote</a>
        </nav>
    </header>

    <main>
        <section>
            <h2>Total votes: <%= totalVotes %></h2>
            <div class="chart-wrap">
                <canvas id="resultsChart" width="800" height="320"></canvas>
            </div>
        </section>

        <section>
            <h3>Raw Results</h3>
            <table>
                <thead><tr><th>ID</th><th>Candidate</th><th>Party</th><th>Votes</th><th>%</th></tr></thead>
                <tbody>
                <%
                    for (Candidate c : candidates) {
                        int votes = c.getVotes();
                        double pct = totalVotes == 0 ? 0.0 : ((votes * 100.0) / totalVotes);
                %>
                    <tr>
                        <td><%= c.getId() %></td>
                        <td><%= c.getName() %></td>
                        <td><%= c.getParty() %></td>
                        <td><%= votes %></td>
                        <td><%= String.format("%.2f", pct) %> %</td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </section>
    </main>

    <script>
        (function() {
            // build arrays from JSP data
            const labels = [
                <% for (int i=0; i<candidates.size(); i++) {
                    Candidate c = candidates.get(i);
                    String safe = c.getName().replace("\"","'").replace("\n"," ");
                %>
                    "<%= safe %>"<%= i < candidates.size()-1 ? "," : "" %>
                <% } %>
            ];

            const data = [
                <% for (int i=0; i<candidates.size(); i++) {
                    Candidate c = candidates.get(i);
                %>
                    <%= c.getVotes() %><%= i < candidates.size()-1 ? "," : "" %>
                <% } %>
            ];

            const ctx = document.getElementById('resultsChart').getContext('2d');
            new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: labels,
                    datasets: [{
                        label: 'Votes',
                        data: data,
                        backgroundColor: 'rgba(11,109,255,0.85)'
                    }]
                },
                options: {
                    responsive: true,
                    scales: {
                        y: { beginAtZero: true, ticks: { precision: 0 } }
                    }
                }
            });
        })();
    </script>
</body>
</html>
