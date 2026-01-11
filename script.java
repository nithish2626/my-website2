const wordsList = [
  "code","javascript","html","css","developer","keyboard","speed",
  "accuracy","function","variable","object","array","logic","design",
  "frontend","backend","debug","program","monkey","typing"
];

const wordsDiv = document.getElementById("words");
const input = document.getElementById("input");
const timeEl = document.getElementById("time");
const wpmEl = document.getElementById("wpm");
const accEl = document.getElementById("accuracy");

let time = 60;
let timer = null;
let correctChars = 0;
let totalChars = 0;

function generateWords() {
  wordsDiv.innerHTML = "";
  for (let i = 0; i < 30; i++) {
    const word = wordsList[Math.floor(Math.random() * wordsList.length)];
    const span = document.createElement("span");
    span.innerText = word + " ";
    span.classList.add("word");
    if (i === 0) span.classList.add("active");
    wordsDiv.appendChild(span);
  }
}

function startTimer() {
  if (timer) return;
  timer = setInterval(() => {
    time--;
    timeEl.innerText = time;
    if (time === 0) {
      clearInterval(timer);
      input.disabled = true;
    }
  }, 1000);
}

input.addEventListener("input", () => {
  startTimer();

  const words = document.querySelectorAll(".word");
  const currentWord = words[0];
  const typed = input.value.trim();

  if (input.value.endsWith(" ")) {
    totalChars += currentWord.innerText.trim().length;
    if (typed === currentWord.innerText.trim()) {
      correctChars += typed.length;
      currentWord.classList.add("correct");
    } else {
      currentWord.classList.add("incorrect");
    }
    wordsDiv.removeChild(currentWord);
    wordsDiv.firstChild.classList.add("active");
    input.value = "";
  }

  const minutes = (60 - time) / 60;
  const wpm = Math.round((correctChars / 5) / minutes) || 0;
  const accuracy = Math.round((correctChars / totalChars) * 100) || 100;

  wpmEl.innerText = wpm;
  accEl.innerText = accuracy;
});

function restartTest() {
  clearInterval(timer);
  timer = null;
  time = 60;
  correctChars = 0;
  totalChars = 0;
  input.disabled = false;
  input.value = "";
  timeEl.innerText = 60;
  wpmEl.innerText = 0;
  accEl.innerText = 100;
  generateWords();
}

generateWords();
