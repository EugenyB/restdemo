let editStudentDialog = document.getElementById("add_student");
editStudentDialog.addEventListener('show.bs.modal', function (event) {
    let button = event.relatedTarget;
    let link = button.getAttribute('data-bs-link');
    document.getElementById("add_student_form").setAttribute('action', link);

    let groupsList = document.getElementById("student_groups");
    let modalTitle = document.getElementById('staticEditLabel');
    let confirmButton = editStudentDialog.querySelector('.change-button');

    if (button.getAttribute('data-bs-ident') === '#edit') {
        let sid = button.getAttribute('data-bs-id');
        let name = button.getAttribute('data-bs-name');
        let rating = button.getAttribute('data-bs-rating');
        let group_id = button.getAttribute('data-bs-group');

        document.getElementById("student_id").setAttribute('value', sid);
        document.getElementById("student_name").setAttribute('value', name);
        document.getElementById("student_rating").setAttribute('value', rating);

        modalTitle.textContent = 'Edit: ' + name + ' (' + sid + ')';

//    if we want to select the option with the given value
        for (let i = 0; i < groupsList.options.length; i++) {
            groupsList.options[i].selected = (groupsList.options[i].value === group_id);
        }

        confirmButton.setAttribute('value', 'Update');
    }  else {
        document.getElementById("student_id").setAttribute('value', '0');
        document.getElementById("student_name").setAttribute('value', '');
        document.getElementById("student_rating").setAttribute('value', '0');

        document.getElementById("student_groups").selectedIndex = 0;
        modalTitle.textContent = 'Add Student';
        confirmButton.setAttribute('value', 'Add');
    }
});