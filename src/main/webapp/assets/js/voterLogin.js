document.getElementById('voterLoginForm').addEventListener('submit', function(e){
    e.preventDefault();
    const username = document.getElementById('username').value.trim();
    if(username) {
        localStorage.setItem('voterUsername', username);
        localStorage.removeItem('hasVoted'); // optional for testing
        window.location.href = 'vote.jsp';
    } else {
        alert("Please enter a username!");
    }
});
