const chatMessages = document.getElementById('chatMessages');
const userInput = document.getElementById('userInput');
const sendBtn = document.getElementById('sendBtn');
const onboardingForm = document.getElementById('onboardingForm');
const onboardingResult = document.getElementById('onboardingResult');
const resultContent = document.getElementById('resultContent');

const API_BASE = 'http://localhost:9091';

// Add message to chat
function addMessage(text, isUser = false) {
    const messageDiv = document.createElement('div');
    messageDiv.className = `message ${isUser ? 'user' : 'ai'}`;
    messageDiv.innerHTML = `
        <div class="bubble">${text.replace(/\n/g, '<br>')}</div>
    `;
    chatMessages.appendChild(messageDiv);
    chatMessages.scrollTop = chatMessages.scrollHeight;
}

// Handle AI Chat
async function handleChat() {
    const query = userInput.value.trim();
    if (!query) return;

    addMessage(query, true);
    userInput.value = '';

    // Show typing indicator (simple)
    const typingId = 'typing-' + Date.now();
    addMessage('...', false);
    const lastMsg = chatMessages.lastElementChild.querySelector('.bubble');
    lastMsg.id = typingId;

    try {
        const response = await fetch(`${API_BASE}/api/ai/ask?q=${encodeURIComponent(query)}`);
        const data = await response.text();
        lastMsg.innerText = data;
    } catch (error) {
        lastMsg.innerText = "Sorry, I couldn't connect to the server. Make sure the backend is running on port 9091.";
        console.error('Chat error:', error);
    }
}

// Handle Onboarding Generation
async function handleOnboarding(e) {
    e.preventDefault();

    const profile = {
        clientName: document.getElementById('clientName').value,
        industry: document.getElementById('industry').value,
        services: document.getElementById('services').value.split(',').map(s => s.trim()),
        region: document.getElementById('region').value,
        tier: document.getElementById('tier').value
    };

    const submitBtn = onboardingForm.querySelector('button');
    const originalBtnText = submitBtn.innerHTML;
    submitBtn.disabled = true;
    submitBtn.innerHTML = '<span>Processing...</span>';

    try {
        const response = await fetch(`${API_BASE}/api/onboarding/generate`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(profile)
        });
        
        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(`Server error: ${response.status} - ${errorText}`);
        }
        
        const data = await response.json();
        
        onboardingResult.classList.remove('hidden');
        resultContent.innerHTML = `
            <p><strong>Summary:</strong> ${data.summary}</p>
            <p style="margin-top:10px"><strong>Next Steps:</strong></p>
            <ul>${data.next_steps.map(step => `<li>${step}</li>`).join('')}</ul>
            <p style="margin-top:10px"><strong>Risk Flags:</strong></p>
            <ul>${data.risk_flags.map(flag => `<li>${flag}</li>`).join('')}</ul>
        `;
        
        addMessage(`I've generated a profile for ${profile.clientName}. Check the sidebar!`);
    } catch (error) {
        alert(error.message);
        console.error('Onboarding error:', error);
    } finally {
        submitBtn.disabled = false;
        submitBtn.innerHTML = originalBtnText;
    }
}

// Event Listeners
sendBtn.addEventListener('click', handleChat);
userInput.addEventListener('keypress', (e) => {
    if (e.key === 'Enter') handleChat();
});
onboardingForm.addEventListener('submit', handleOnboarding);
