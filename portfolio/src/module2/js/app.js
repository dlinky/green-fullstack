let reviewCount = 0;

function addReviewCount() {
    reviewCount += 1;
    if (reviewCount >= 3) console.log('잘하고 있어요!');
    else console.log('한 번 더 해 봐요!');
}

const messageEl = document.querySelector("#message");
const startButton = document.querySelector("#startButton");
startButton.addEventListener('click', function() {
    messageEl.textContent = "복습을 시작합니다!";
});

const topicInput = document.querySelector("#topicInput");
const addButton = document.querySelector("#addButton");
const reviewList = document.querySelector("#reviewList");

function addTopic() {
  const newItem = document.createElement("li");
  const topic = topicInput.value.trim();
  if (topic === "") {
    alert("복습할 주제를 입력해 주세요.");
    return;
  }
  
  newItem.textContent = topic;
  reviewList.appendChild(newItem);
  topicInput.value = "";
}

addButton.addEventListener("click", addTopic);