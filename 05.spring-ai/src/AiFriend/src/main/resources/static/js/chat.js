const form = document.querySelector("#chat-form");
const messages = document.querySelector("#messages");
const conversationText = document.querySelector("#conversationId");
let conversationId = "";

function addMessage(sender, messageText) {
    const bubble = document.createElement("li");
    bubble.className = "bubble";
    if (sender === "me") {
        bubble.classList.add("me");
    } else if (sender === "ai") {
        bubble.classList.add("ai");
    }
    
    const message = document.createElement("p");
    message.className = "message";
    message.textContent = messageText;
    const sentTime = document.createElement("p");
    sentTime.className = "bubble-time";
    sentTime.textContent = new Date().toLocaleTimeString('ko-KR', {
        hour: '2-digit',
        minute: '2-digit',
        hour12: false
    });

    bubble.append(message, sentTime);

    messages.append(bubble);
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const questionInput = document.querySelector("#question");
    let question = questionInput.value;
    addMessage("me", question);
    questionInput.value = "";

    const response = await fetch("/api/chat", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({question, conversationId})
    });

    console.log(JSON.stringify({question, conversationId}));

    const answer = await response.json();
    conversationText.textContent = answer.conversationId;
    conversationId = answer.conversationId;
    addMessage("ai", answer.answer);
});