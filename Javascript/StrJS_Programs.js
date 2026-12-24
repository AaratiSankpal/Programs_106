const readline = require("readline");

const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

// 1. Count the number of vowels in a given string
function countVowels(str) {
  let count = 0;
  const vowels = "aeiouAEIOU";
  for (let ch of str) {
    if (vowels.includes(ch)) count++;
  }
  return count;
}

// 2. Check if a string is a palindrome
function isPalindrome(str) {
  const clean = str.toLowerCase().replace(/[^a-z0-9]/g, "");
  const reversed = clean.split("").reverse().join("");
  return clean === reversed;
}

// 3. Extract the first word of a sentence
function firstWord(sentence) {
  return sentence.trim().split(/\s+/)[0] || "";
}

// 4. Replace all spaces in a string with hyphens (-)
function spacesToHyphens(str) {
  return str.replaceAll(" ", "-");
}

// 5. Split a string into an array of words
function splitToWords(str) {
  const trimmed = str.trim();
  return trimmed ? trimmed.split(/\s+/) : [];
}

// 6. Convert the first letter of each word in a string to uppercase
function capitalizeWords(str) {
  return str
    .split(" ")
    .map((word) => (word ? word[0].toUpperCase() + word.slice(1) : ""))
    .join(" ");
}

// 7. Reverse the characters in a string manually (without built-in functions)
function reverseManual(str) {
  let result = "";
  for (let i = str.length - 1; i >= 0; i--) {
    result += str[i];
  }
  return result;
}

// 8. Count the number of occurrences of a specific character in a string
function countChar(str, target) {
  let count = 0;
  for (let ch of str) {
    if (ch === target) count++;
  }
  return count;
}

// 9. Remove all non-alphanumeric characters from a string
function removeNonAlphanumeric(str) {
  return str.replace(/[^a-zA-Z0-9]/g, "");
}

// 10. Check if a string starts and ends with the same character
function sameStartAndEnd(str) {
  if (str.length === 0) return false;
  return str[0] === str[str.length - 1];
}

// 11. Convert given string to capitalize (first letter uppercase)
function capitalizeString(str) {
  if (!str) return "";
  return str[0].toUpperCase() + str.slice(1);
}

// 12. Convert given string to lower case
function toLower(str) {
  return str.toLowerCase();
}

const ask = (question) =>
  new Promise((resolve) => rl.question(question, resolve));

async function runAllAssignments() {
  console.log("=== JavaScript String Assignments (1 - 12) ===\n");

  const s1 = await ask("1. Enter a string to count vowels: ");
  console.log("   Vowels:", countVowels(s1), "\n");

  const s2 = await ask("2. Enter a string to check palindrome: ");
  console.log("   Is palindrome:", isPalindrome(s2), "\n");

  const s3 = await ask("3. Enter a sentence to extract first word: ");
  console.log("   First word:", firstWord(s3), "\n");

  const s4 = await ask("4. Enter a string to replace spaces with '-': ");
  console.log("   Result:", spacesToHyphens(s4), "\n");

  const s5 = await ask("5. Enter a string to split into words: ");
  console.log("   Words:", splitToWords(s5), "\n");

  const s6 = await ask("6. Enter a string to capitalize each word: ");
  console.log("   Result:", capitalizeWords(s6), "\n");

  const s7 = await ask("7. Enter a string to reverse manually: ");
  console.log("   Reversed:", reverseManual(s7), "\n");

  const s8 = await ask("8. Enter a string to count character in: ");
  const ch8 = await ask("   Enter target character: ");
  console.log("   Occurrences:", countChar(s8, ch8[0] || ""), "\n");

  const s9 = await ask("9. Enter a string to remove non-alphanumeric chars: ");
  console.log("   Clean:", removeNonAlphanumeric(s9), "\n");

  const s10 = await ask("10. Enter a string to check same start/end char: ");
  console.log("   Result:", sameStartAndEnd(s10), "\n");

  const s11 = await ask("11. Enter a string to capitalize: ");
  console.log("   Result:", capitalizeString(s11), "\n");

  const s12 = await ask("12. Enter a string to convert to lowercase: ");
  console.log("   Result:", toLower(s12), "\n");

  rl.close();
}

runAllAssignments();