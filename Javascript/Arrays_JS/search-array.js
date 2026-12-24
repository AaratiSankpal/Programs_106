const items = ["Audi", "BMW", "Mercedes", "Toyota", "Honda", "Hyundai","Defender"];

const searchInput = document.getElementById("searchInput");
const searchBtn = document.getElementById("searchBtn");
const arrayItemsEl = document.getElementById("arrayItems");
const resultMessageEl = document.getElementById("resultMessage");

function renderArray(matchedIndexes = []) {
  arrayItemsEl.innerHTML = "";

  items.forEach((item, index) => {
    const li = document.createElement("li");
    li.className = "array-item";
    if (matchedIndexes.includes(index)) {
      li.classList.add("highlight");
    }
    li.textContent = item;
    arrayItemsEl.appendChild(li);
  });
}

function searchArray() {
  const query = searchInput.value.trim().toLowerCase();

  if (!query) {
    renderArray([]);
    resultMessageEl.textContent = "Please enter a value to search.";
    resultMessageEl.className = "result-message error";
    searchInput.focus();
    return;
  }

  const matchedIndexes = items
    .map((item, index) => (item.toLowerCase().includes(query) ? index : -1))
    .filter((index) => index !== -1);

  renderArray(matchedIndexes);

  if (matchedIndexes.length > 0) {
    const matches = matchedIndexes.map((index) => items[index]);
    resultMessageEl.textContent = matches.join(", ");
    resultMessageEl.className = "result-message";
  } else {
    resultMessageEl.textContent = "No matches found";
    resultMessageEl.className = "result-message error";
  }
}

searchBtn.addEventListener("click", searchArray);

searchInput.addEventListener("keydown", (event) => {
  if (event.key === "Enter") {
    searchArray();
  }
});

renderArray();