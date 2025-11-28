
let myAddGroupDialog = document.getElementById("add_group");
myAddGroupDialog.addEventListener('show.bs.modal', function (event) {
    let button = event.relatedTarget;
    let link = button.getAttribute('data-bs-link');
    let form = document.getElementById("add_group_form");
    form.setAttribute('action', link);

    let name = button.getAttribute('data-bs-name');
    let major = button.getAttribute('data-bs-major');
    let approveButton = document.getElementById("approve_group");
    let nameEdit = document.getElementById("group_name");
    let majorEdit = document.getElementById("major");
    let idField = document.getElementById("group_id");

    let dialogTitle = myAddGroupDialog.querySelector('.modal-title');
    if (button.getAttribute('data-bs-ident') === '#add') {
        idField.value = '0';
        nameEdit.value = '';
        majorEdit.value = '';

        approveButton.textContent = "Add Group";
        dialogTitle.textContent = "New Group";
    } else {
        idField.value = button.getAttribute('data-bs-id');
        nameEdit.value = name;
        majorEdit.value = major;

        dialogTitle.textContent = "Edit Group";
        approveButton.textContent = "Update Group";
    }
});