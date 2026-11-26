// Demo credentials helper
function fillDemo(username, password) {
    const userField = document.getElementById('username');
    const passField = document.getElementById('password');
    if (userField && passField) {
        userField.value = username;
        passField.value = password;
        userField.focus();
    }
}

// Password toggle helper
function togglePasswordVisibility(inputId, iconId) {
    const input = document.getElementById(inputId);
    const icon = document.getElementById(iconId);
    if (input) {
        if (input.type === 'password') {
            input.type = 'text';
            if (icon) icon.textContent = '🔒';
        } else {
            input.type = 'password';
            if (icon) icon.textContent = '👁';
        }
    }
}

// Filter tables by search query
function filterTable(inputId, tableId) {
    const input = document.getElementById(inputId);
    const table = document.getElementById(tableId);
    if (!input || !table) return;

    const filter = input.value.toLowerCase();
    const rows = table.getElementsByTagName('tbody')[0].getElementsByTagName('tr');

    for (let i = 0; i < rows.length; i++) {
        const text = rows[i].textContent.toLowerCase();
        rows[i].style.display = text.indexOf(filter) > -1 ? '' : 'none';
    }
}

// Modal open/close helpers
function openEditModal(id, fullName, phone, department, designation, salary, role) {
    const modal = document.getElementById('editUserModal');
    if (!modal) return;

    document.getElementById('editUserId').value = id;
    document.getElementById('editFullName').value = fullName;
    document.getElementById('editPhone').value = phone || '';
    document.getElementById('editDepartment').value = department || '';
    document.getElementById('editDesignation').value = designation || '';
    document.getElementById('editSalary').value = salary || 0;
    
    const roleSelect = document.getElementById('editRole');
    if (roleSelect && role) {
        roleSelect.value = role;
    }

    modal.style.display = 'flex';
}

function closeEditModal() {
    const modal = document.getElementById('editUserModal');
    if (modal) {
        modal.style.display = 'none';
    }
}

// Close modal if backdrop clicked
window.onclick = function(event) {
    const modal = document.getElementById('editUserModal');
    if (event.target === modal) {
        modal.style.display = 'none';
    }
};
