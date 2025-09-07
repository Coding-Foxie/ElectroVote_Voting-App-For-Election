// Example: login form submit handler
document.getElementById("loginForm").addEventListener("submit", function (e) {
    e.preventDefault(); // prevent form submission

    const username = document.getElementById("username").value.trim();
    if (!username) {
        alert("Please enter your username.");
        return;
    }

    // Store current user in localStorage
    localStorage.setItem("currentUser", username);

    // Redirect to voting page
    window.location.href = "vote.html";
});
