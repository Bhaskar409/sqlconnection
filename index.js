const baseUrl = "http://localhost:8080/test";

// Fetch and render table
function loadTable() {
    fetch(`${baseUrl}/all`)
        .then(res => res.json())
        .then(data => {
            const tbody = document.getElementById("table-body");
            tbody.innerHTML = "";
            data.forEach(row => {
                const tr = document.createElement("tr");
                tr.innerHTML = `<td>${row.id}</td><td>${row.name}</td>`;
                tbody.appendChild(tr);
            });
        })
        .catch(err => console.error("Error fetching table:", err));
}

// Add a new record
function addRecord() {
    const id = document.getElementById("id").value;
    const name = document.getElementById("name").value;

    if(!id || !name) {
        alert("Both ID and Name are required!");
        return;
    }

    fetch(`${baseUrl}/add?id=${id}&name=${encodeURIComponent(name)}`, {
        method: "POST"
    })
    .then(res => res.json())
    .then(data => {
        console.log("Updated table:", data);
        loadTable(); // refresh table
    })
    .catch(err => console.error("Error adding record:", err));
}

// Initial load
loadTable();