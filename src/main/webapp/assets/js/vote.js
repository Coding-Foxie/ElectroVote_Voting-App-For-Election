const voter = localStorage.getItem("voterUsername");

if (!voter) {
	alert("Please login first!");
	window.location.href = "voterLogin.jsp";
}

function castVote(candidateId) {
  const hasVoted = localStorage.getItem(`hasVoted_${voter}`);

  if (hasVoted) {
    alert("You have already voted!");
    return;
  }

  localStorage.setItem(`vote_${voter}`, candidateId);
  localStorage.setItem(`hasVoted_${hasVoted}`, "true");
  alert("Your vote has been recorded!");
  document.getElementById("voteButton-" + candidateId).disabled = true;
}

window.onload = function () {
  if (localStorage.getItem(`hasVoted_${voter}`)) {
    document.querySelectorAll(".vote-btn").forEach(btn => btn.disabled = true);
    document.getElementById("status").textContent = "You already voted.";
  }
};
