const marks = [];

const markInput = document.getElementById("markInput");
const addMarkBtn = document.getElementById("addMarkBtn");
const calculateBtn = document.getElementById("calculateBtn");
const resetBtn = document.getElementById("resetBtn");
const statusMessage = document.getElementById("statusMessage");

const totalMarksEl = document.getElementById("totalMarks");
const averageMarksEl = document.getElementById("averageMarks");
const highestMarkEl = document.getElementById("highestMark");
const lowestMarkEl = document.getElementById("lowestMark");

function formatNumber(value) {
  return Number.isInteger(value) ? String(value) : value.toFixed(2);
}

function addMark() {
  const rawValue = markInput.value.trim();
  const mark = Number(rawValue);

  if (rawValue === "" || Number.isNaN(mark) || mark < 0 || mark > 100) {
    statusMessage.textContent = "Please enter a valid mark between 0 and 100.";
    markInput.focus();
    return;
  }

  marks.push(mark);
  markInput.value = "";
  markInput.focus();
  statusMessage.textContent = `Marks stored (${marks.length}): [${marks.join(", ")}]`;
}

function calculateMarks() {
  if (marks.length === 0) {
    statusMessage.textContent = "Add at least one mark before calculating.";
    return;
  }

  const total = marks.reduce((sum, current) => sum + current, 0);
  const average = total / marks.length;
  const highest = Math.max(...marks);
  const lowest = Math.min(...marks);

  totalMarksEl.textContent = formatNumber(total);
  averageMarksEl.textContent = formatNumber(average);
  highestMarkEl.textContent = formatNumber(highest);
  lowestMarkEl.textContent = formatNumber(lowest);
  statusMessage.textContent = `Calculated from ${marks.length} mark(s): [${marks.join(", ")}]`;
}

function resetCalculator() {
  marks.length = 0;
  markInput.value = "";
  totalMarksEl.textContent = "-";
  averageMarksEl.textContent = "-";
  highestMarkEl.textContent = "-";
  lowestMarkEl.textContent = "-";
  statusMessage.textContent = "Cleared all marks and inputs.";
  markInput.focus();
}

addMarkBtn.addEventListener("click", addMark);
calculateBtn.addEventListener("click", calculateMarks);
resetBtn.addEventListener("click", resetCalculator);

markInput.addEventListener("keydown", (event) => {
  if (event.key === "Enter") {
    addMark();
  }
});