const readline = require("readline");

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

function calculate(a, operator, b) {
  switch (operator) {
    case "+":
      return a + b;
    case "-":
      return a - b;
    case "*":
      return a * b;
    case "/":
      return b === 0 ? "Error: Cannot divide by zero" : a / b;
    case "%":
      return b === 0 ? "Error: Cannot divide by zero" : a % b;
    default:
      return "Invalid operator";
  }
}

rl.question("Enter first number: ", (first) => {
  rl.question("Enter operator (+, -, *, /, %): ", (op) => {
    rl.question("Enter second number: ", (second) => {
      const a = parseFloat(first);
      const b = parseFloat(second);

      if (Number.isNaN(a) || Number.isNaN(b)) {
        console.log("Please enter valid numbers.");
      } else {
        console.log("Result:", calculate(a, op.trim(), b));
      }
      rl.close();
    });
  });
});no