const BASE_URL = "http://localhost:8080/api/accounts";

function showMessage(msg) {
    alert(msg);
}

// Create
function createAccount() {
    fetch(BASE_URL, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            accountHolderName: name.value,
            balance: balance.value
        })
    })
    .then(res => res.json())
    .then(() => showMessage("✅ Account Created"));
}

// Deposit
function deposit() {
    fetch(`${BASE_URL}/${depositId.value}/deposit`, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({amount: depositAmount.value})
    })
    .then(res => res.json())
    .then(() => showMessage("💰 Deposited"));
}

// Withdraw
function withdraw() {
    fetch(`${BASE_URL}/${withdrawId.value}/withdrow`, {
        method: "PUT",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({amount: withdrawAmount.value})
    })
    .then(res => res.json())
    .then(() => showMessage("💸 Withdrawn"));
}

// Get All
function getAll() {
    fetch(BASE_URL)
    .then(res => res.json())
    .then(data => {
        let html = "";
        data.forEach(acc => {
            html += `
            <div class="account-box">
                <b>ID:</b> ${acc.id}<br>
                <b>Name:</b> ${acc.accountHolderName}<br>
                <b>Balance:</b> ₹${acc.balance}
            </div>`;
        });
        accounts.innerHTML = html;
    });
}