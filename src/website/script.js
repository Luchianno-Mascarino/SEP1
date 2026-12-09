
const menuBtn = document.getElementById("menu-btn");
const navLinks = document.getElementById("nav-links");

if (menuBtn && navLinks) {
  menuBtn.addEventListener("click", function () {
    navLinks.classList.toggle("open");
  });
}


let libraryGames = [];


const statTotal = document.getElementById("stat-total");
const statAvailable = document.getElementById("stat-available");
const statPlayed = document.getElementById("stat-played");
const catalogGrid = document.getElementById("catalog-grid");
const searchInput = document.getElementById("search-input");
const categorySelect = document.getElementById("category-select");

if (statTotal || catalogGrid) {
  fetch("games.json")
    .then(function (response) {
      return response.json();
    })
    .then(function (data) {
      libraryGames = data;
      updateHomeStats();
      renderCatalog();
    })
    .catch(function (error) {
      console.error("Error loading games.json:", error);
      if (catalogGrid) {
        catalogGrid.innerHTML =
          '<div class="card"><p>Could not load games.json. Open the site with Live Server or GitHub Pages.</p></div>';
      }
    });
}




function updateHomeStats() {
  if (!statTotal || !statAvailable || !statPlayed) return;

  let availableCount = 0;
  let playedCount = 0;

  for (let i = 0; i < libraryGames.length; i++) {
    const statusText = (libraryGames[i].status || "").toLowerCase();
    if (!statusText.includes("lent")) {
      availableCount++;
    }
    if (statusText.includes("played") && !statusText.includes("not played")) {
      playedCount++;
    }
  }

  statTotal.textContent = libraryGames.length;
  statAvailable.textContent = availableCount;
  statPlayed.textContent = playedCount;
}




function renderCatalog() {
  if (!catalogGrid) return;

  const query = searchInput.value.toLowerCase().trim();
  const selectedCategory = categorySelect.value;
  let html = "";

  for (let i = 0; i < libraryGames.length; i++) {
    const game = libraryGames[i];
    const title = game.title || "Untitled";
    const publisher = game.publisher || "Unknown";
    const categories = game.categories || [];
    const releaseDate = game.releaseDate || "N/A";
    const status = game.status || "Available";
    const description = game.description || "No description available.";

    const matchesSearch =
      title.toLowerCase().includes(query) ||
      publisher.toLowerCase().includes(query);

    const matchesCategory =
      selectedCategory === "ALL" || categories.includes(selectedCategory);

    if (matchesSearch && matchesCategory) {
      let tagsHtml = "";
      for (let j = 0; j < categories.length; j++) {
        tagsHtml += '<span class="tag">' + categories[j] + "</span>";
      }

      const isLent = status.toLowerCase().includes("lent");
      const statusClass = isLent ? "status-lent" : "status-available";

      html +=
        '<div class="card">' +
          "<h3>" + title + "</h3>" +
          '<p class="game-meta"><strong>Publisher:</strong> ' + publisher + "</p>" +
          '<p class="game-meta"><strong>Release Date:</strong> ' + releaseDate + "</p>" +
          "<div>" + tagsHtml + "</div>" +
          '<div><span class="' + statusClass + '">' + status + "</span></div>" +
          '<p class="game-desc">' + description + "</p>" +
        "</div>";
    }
  }

  if (html === "") {
    html = '<div class="card"><p>No games match your search.</p></div>';
  }

  catalogGrid.innerHTML = html;
}

if (searchInput && categorySelect) {
  searchInput.addEventListener("input", renderCatalog);
  categorySelect.addEventListener("change", renderCatalog);
}