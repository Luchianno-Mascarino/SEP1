// "games" is a list made by the Java program. It comes from games-data.js.

var searchBox = document.getElementById("searchBox");
var categoryBox = document.getElementById("categoryBox");
var gameList = document.getElementById("gameList");
var count = document.getElementById("count");
var sortBox = document.getElementById("sortBox");
var resetFiltersBtn = document.getElementById("resetFiltersBtn");

// Fills the category drop-down with every category that exists in the library
function fillCategories() {
  var found = [];

  for (var i = 0; i < games.length; i++) {
    for (var j = 0; j < games[i].categories.length; j++) {
      var category = games[i].categories[j];
      if (!found.includes(category)) {
        found.push(category);
      }
    }
  }

  found.sort();

  for (var k = 0; k < found.length; k++) {
    var option = document.createElement("option");
    option.value = found[k];
    option.textContent = found[k];
    categoryBox.appendChild(option);
  }
}

// True if the game fits the search text and the chosen category
function gameMatches(game, searchText, category) {
  var text = (game.title + " " + game.publisher).toLowerCase();

  if (!text.includes(searchText)) {
    return false;
  }
  if (category !== "" && !game.categories.includes(category)) {
    return false;
  }
  return true;
}

// Escapes special characters so a title like "<b>" is shown as text, not as HTML
function safe(text) {
  var div = document.createElement("div");
  div.textContent = text;
  return div.innerHTML;
}

// Draws the games that match the search, category, and sort order
function showGames() {
  var searchText = searchBox.value.trim().toLowerCase();
  var category = categoryBox.value;
  var filtered = [];

  for (var i = 0; i < games.length; i++) {
    var game = games[i];

    if (gameMatches(game, searchText, category)) {
      filtered.push(game);
    }
  }

  var sortBy = sortBox ? sortBox.value : "default";
  if (sortBy === "title") {
    filtered.sort(function (a, b) {
      return a.title.localeCompare(b.title);
    });
  } else if (sortBy === "publisher") {
    filtered.sort(function (a, b) {
      return a.publisher.localeCompare(b.publisher);
    });
  }

  var html = "";
  var shown = filtered.length;

  for (var k = 0; k < filtered.length; k++) {
    var item = filtered[k];
    html += '<div class="game">';
    html += "<h2>" + safe(item.title) + "</h2>";
    if (item.publisher !== "") {
      html += '<p><span class="label">Publisher:</span> ' + safe(item.publisher) + "</p>";
    }
    if (item.categories.length > 0) {
      html += '<p><span class="label">Categories:</span> ' + safe(item.categories.join(", ")) + "</p>";
    }
    if (item.releaseDate !== "") {
      html += '<p><span class="label">Release date:</span> ' + safe(item.releaseDate) + "</p>";
    }
    html += '<p><span class="status">' + safe(item.status) + "</span></p>";
    if (item.description !== "") {
      html += "<p>" + safe(item.description) + "</p>";
    }
    html += "</div>";
  }

  if (games.length === 0) {
    html = '<p class="message">The library is empty. Add games in the Java program and press "Export to Website".</p>';
  } else if (shown === 0) {
    html = '<p class="message">No games found.</p>';
  }

  gameList.innerHTML = html;
  count.textContent = shown + " of " + games.length + " games";
}

function resetCatalogFilters() {
  searchBox.value = "";
  categoryBox.value = "";
  if (sortBox) {
    sortBox.value = "default";
  }
  showGames();
}

// Run the code
fillCategories();
showGames();
searchBox.addEventListener("input", showGames);
categoryBox.addEventListener("change", showGames);
if (sortBox) {
  sortBox.addEventListener("change", showGames);
}
if (resetFiltersBtn) {
  resetFiltersBtn.addEventListener("click", resetCatalogFilters);
}
