const numbers = [];
let evenNumbers = [];
let oddNumbers = [];

const numberInput = document.getElementById("numberInput");
const addNumberBtn = document.getElementById("addNumberBtn");
const showEvenBtn = document.getElementById("showEvenBtn");
const showOddBtn = document.getElementById("showOddBtn");
const clearBtn = document.getElementById("clearBtn");

const errorMessage = document.getElementById("errorMessage");
const originalArrayBox = document.getElementById("originalArrayBox");
const evenNumbersBox = document.getElementById("evenNumbersBox");
const oddNumbersBox = document.getElementById("oddNumbersBox");

function renderPills(container, values, emptyLabel) {
  container.innerHTML = "";

  if (!values || values.length === 0) {
    const span = document.createElement("span");
    span.className = "empty-text";
    span.textContent = emptyLabel;
    container.appendChild(span);
    return;
  }

  values.forEach((num) => {
    const pill = document.createElement("span");
    pill.className = "num-pill";
    pill.textContent = String(num);
    container.appendChild(pill);
  });
}

function addNumber() {
  const raw = numberInput.value.trim();
  const parsed = Number(raw);

  if (raw === "" || !Number.isInteger(parsed)) {
    errorMessage.textContent = "Please enter a valid whole number.";
    numberInput.focus();
    return;
  }

  errorMessage.textContent = "";
  numbers.push(parsed);
  numberInput.value = "";
  numberInput.focus();

  renderPills(originalArrayBox, numbers, "No numbers added yet.");
}

function showEven() {
  evenNumbers = numbers.filter((num) => num % 2 === 0);
  renderPills(evenNumbersBox, evenNumbers, "No even numbers.");
}

function showOdd() {
  oddNumbers = numbers.filter((num) => Math.abs(num % 2) === 1);
  renderPills(oddNumbersBox, oddNumbers, "No odd numbers.");
}

function clearAll() {
  numbers.length = 0;
  evenNumbers = [];
  oddNumbers = [];
  numberInput.value = "";
  errorMessage.textContent = "";

  renderPills(originalArrayBox, numbers, "No numbers added yet.");
  renderPills(evenNumbersBox, evenNumbers, "Click \"Show Even\" to filter.");
  renderPills(oddNumbersBox, oddNumbers, "Click \"Show Odd\" to filter.");
}

addNumberBtn.addEventListener("click", addNumber);
showEvenBtn.addEventListener("click", showEven);
showOddBtn.addEventListener("click", showOdd);
clearBtn.addEventListener("click", clearAll);

numberInput.addEventListener("keydown", (event) => {
  if (event.key === "Enter") {
    addNumber();
  }
});

clearAll();