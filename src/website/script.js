// Mobile menu button
let menuBtn = document.getElementById("menu-btn");
let navLinks = document.getElementById("nav-links");

if (menuBtn != null) {
  menuBtn.addEventListener("click", function () {
    navLinks.classList.toggle("open");
  });
}

// List of games loaded from games.json
let allGames = [];

// Elements from Home page
let statTotal = document.getElementById("stat-total");
let statAvailable = document.getElementById("stat-available");
let statPlayed = document.getElementById("stat-played");

// Elements from Catalog page
let catalogList = document.getElementById("catalog-list");
let searchInput = document.getElementById("search-input");
let categorySelect = document.getElementById("category-select");

// Load games.json only on pages that need it (Home and Catalog)
if (statTotal != null || catalogList != null) {
  fetch("games.json")
    .then(function (response) {
      return response.json();
    })
    .then(function (data) {
      allGames = data;
      showHomeStats();
      showGames();
    })
    .catch(function (error) {
      console.log("Error loading games.json:", error);
      if (catalogList != null) {
        catalogList.innerHTML = '<div class="box"><p>Could not load games.json.</p></div>';
      }
    });
}

// Update the 3 boxes on Home page
function showHomeStats() {
  if (statTotal == null) {
    return;
  }

  let availableCount = 0;
  let playedCount = 0;

  for (let i = 0; i < allGames.length; i++) {
    let status = allGames[i].status.toLowerCase();

    if (!status.includes("lent")) {
      availableCount++;
    }

    if (status.includes("played") && !status.includes("not played")) {
      playedCount++;
    }
  }

  statTotal.textContent = allGames.length;
  statAvailable.textContent = availableCount;
  statPlayed.textContent = playedCount;
}

// Show game boxes on Catalog page
function showGames() {
  if (catalogList == null) {
    return;
  }

  let searchText = searchInput.value.toLowerCase();
  let chosenCategory = categorySelect.value;
  let resultHtml = "";

  for (let i = 0; i < allGames.length; i++) {
    let game = allGames[i];

    let title = game.title;
    let publisher = game.publisher;
    if (publisher == "") {
      publisher = "Unknown";
    }

    let releaseDate = game.releaseDate;
    if (releaseDate == "") {
      releaseDate = "N/A";
    }

    let description = game.description;
    if (description == "") {
      description = "No description available.";
    }

    // Check if title or publisher matches search text
    let matchesSearch = false;
    if (title.toLowerCase().includes(searchText) || publisher.toLowerCase().includes(searchText)) {
      matchesSearch = true;
    }

    // Check if category matches dropdown
    let matchesCategory = false;
    if (chosenCategory == "ALL" || game.categories.includes(chosenCategory)) {
      matchesCategory = true;
    }

    if (matchesSearch && matchesCategory) {
      let tagsHtml = "";
      for (let j = 0; j < game.categories.length; j++) {
        tagsHtml += '<span class="tag">' + game.categories[j] + '</span>';
      }

      let statusClass = "status-available";
      if (game.status.toLowerCase().includes("lent")) {
        statusClass = "status-lent";
      }

      resultHtml += '<div class="box">';
      resultHtml += '<h3>' + title + '</h3>';
      resultHtml += '<p class="game-info"><strong>Publisher:</strong> ' + publisher + '</p>';
      resultHtml += '<p class="game-info"><strong>Release Date:</strong> ' + releaseDate + '</p>';
      resultHtml += '<div>' + tagsHtml + '</div>';
      resultHtml += '<div><span class="' + statusClass + '">' + game.status + '</span></div>';
      resultHtml += '<p class="game-description">' + description + '</p>';
      resultHtml += '</div>';
    }
  }

  if (resultHtml == "") {
    resultHtml = '<div class="box"><p>No games found.</p></div>';
  }

  catalogList.innerHTML = resultHtml;
}

// Update catalog when user types or changes category
if (searchInput != null) {
  searchInput.addEventListener("input", showGames);
  categorySelect.addEventListener("change", showGames);
}