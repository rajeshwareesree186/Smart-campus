
const requestForm = document.getElementById("requestForm");

requestForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const message = document.getElementById("message");
    const submitBtn = document.getElementById("submitBtn");

    const requestData = {
        title: document.getElementById("requestTitle").value.trim(),

        description: document.getElementById("requestDescription").value.trim(),

        priority: document.getElementById("requestPriority").value,

        user: {
            userId: Number(document.getElementById("userId").value)
        },

        asset: {
            assetId: Number(document.getElementById("assetId").value)
        }
    };

    if (!requestData.title || !requestData.description ||
        !requestData.user.userId || !requestData.asset.assetId) {

        message.textContent = "Please fill in all required fields.";
        message.className = "error";
        return;
    }

    submitBtn.disabled = true;
    submitBtn.innerHTML = "Submitting...";

    message.textContent = "";

    try {

        const response = await fetch("/api/requests", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(requestData)

        });

        const responseText = await response.text();

        if (!response.ok) {
            throw new Error(responseText || "Unable to create request.");
        }

        message.textContent = "✓ Service request saved successfully!";
        message.className = "success";

        requestForm.reset();

    } catch (error) {

        console.error("Request Error:", error);

        message.textContent = "Error: " + error.message;
        message.className = "error";

    } finally {

        submitBtn.disabled = false;

        submitBtn.innerHTML =
            '<i class="fa-solid fa-paper-plane"></i> Submit Request';

    }

});
