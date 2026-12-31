const form = document.querySelector("#chat-form");
const messages = document.querySelector("#messages");
const conversationText = document.querySelector("#conversationId");
const questionInput = document.querySelector("#question");
const submitButton = form.querySelector("button[type=submit]");
let conversationId = "";

function addMessage(role, messageText) {
    const bubble = document.createElement("li");
    bubble.className = "bubble " + role;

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

// 응답을 기다리는 동안 입력을 막아 중복 전송을 방지
function setSending(sending) {
    questionInput.disabled = sending;
    submitButton.disabled = sending;
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const question = questionInput.value.trim();
    if (!question) return;

    addMessage("user", question);
    questionInput.value = "";
    setSending(true);

    try {
        const response = await fetch("/api/chat", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ question, conversationId })
        });
        const data = await response.json().catch(() => ({}));

        if (!response.ok) {
            // 실패해도 conversationId는 그대로 유지
            addMessage("error", data.message ?? `오류가 발생했어. (${response.status})`);
            return;
        }

        conversationId = data.conversationId;
        conversationText.textContent = conversationId;
        addMessage("assistant", data.answer);
    } catch (error) {
        addMessage("error", "서버에 연결하지 못했어. 잠시 후 다시 시도해 줘.");
    } finally {
        setSending(false);
        questionInput.focus();
    }
});
