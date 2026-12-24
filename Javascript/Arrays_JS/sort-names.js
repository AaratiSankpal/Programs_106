const names = [];

const nameInput = document.getElementById("nameInput");
const addNameBtn = document.getElementById("addNameBtn");
const sortNamesBtn = document.getElementById("sortNamesBtn");
const resetNamesBtn = document.getElementById("resetNamesBtn");
const namesListEl = document.getElementById("namesList");
const statusTextEl = document.getElementById("statusText");

function renderNames() {
  namesListEl.innerHTML = "";

  if (names.length === 0) {
    const emptyLi = document.createElement("li");
    emptyLi.className = "empty-row";
    emptyLi.textContent = "No names added yet.";
    namesListEl.appendChild(emptyLi);
    return;
  }

  names.forEach((name) => {
    const li = document.createElement("li");
    li.className = "name-row";
    li.textContent = name;
    namesListEl.appendChild(li);
  });
}

function addName() {
  const value = nameInput.value.trim();

  if (!value) {
    statusTextEl.textContent = "Please enter a name before adding.";
    nameInput.focus();
    return;
  }

  names.push(value);
  nameInput.value = "";
  nameInput.focus();
  statusTextEl.textContent = `Current order: ${names.join(", ")}`;
  renderNames();
}

function sortNames() {
  if (names.length === 0) {
    statusTextEl.textContent = "Add at least one name to sort.";
    return;
  }

  names.sort((a, b) => a.localeCompare(b, undefined, { sensitivity: "base" }));
  statusTextEl.textContent = `Sorted alphabetically: ${names.join(", ")}`;
  renderNames();
}

function resetNames() {
  names.length = 0;
  nameInput.value = "";
  statusTextEl.textContent = "Cleared all names.";
  renderNames();
  nameInput.focus();
}

addNameBtn.addEventListener("click", addName);
sortNamesBtn.addEventListener("click", sortNames);
resetNamesBtn.addEventListener("click", resetNames);

nameInput.addEventListener("keydown", (event) => {
  if (event.key === "Enter") {
    addName();
  }
});

renderNames();