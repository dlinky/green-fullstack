const form = document.querySelector("#chat-form");

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const question = document.querySelector("#question").value;
    const response = await fetch("/api/chat", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({question})
    });

    const data = await response.json();
    console.log(data);
});