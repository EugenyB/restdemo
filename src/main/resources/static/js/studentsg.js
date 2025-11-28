let editStudentDialog = document.getElementById("add_student");
editStudentDialog.addEventListener('show.bs.modal', function (event) {
    let button = event.relatedTarget;
    let link = button.getAttribute('data-bs-link');

    document.getElementById("add_student_form").setAttribute('action', link);

    let groupsList = document.getElementById("student_groups");
    let modalTitle = document.getElementById('staticEditLabel');
    let confirmButton = editStudentDialog.querySelector('.change-button');
    let group_id = button.getAttribute('data-bs-group');

    if (button.getAttribute('data-bs-ident') === '#edit') {
        let sid = button.getAttribute('data-bs-id');
        let name = button.getAttribute('data-bs-name');
        let rating = button.getAttribute('data-bs-rating');

        document.getElementById("student_id").setAttribute('value', sid);
        document.getElementById("student_name").setAttribute('value', name);
        document.getElementById("student_rating").setAttribute('value', rating);

        modalTitle.textContent = 'Edit: ' + name + ' (' + sid + ')';

        confirmButton.setAttribute('value', 'Update');
    }  else {
        document.getElementById("student_id").setAttribute('value', '0');
        document.getElementById("student_name").setAttribute('value', '');
        document.getElementById("student_rating").setAttribute('value', '0');

        modalTitle.textContent = 'Add Student';
        confirmButton.setAttribute('value', 'Add');
    }

    for (let i = 0; i < groupsList.options.length; i++) {
        groupsList.options[i].selected = (groupsList.options[i].value === group_id);
    }
});