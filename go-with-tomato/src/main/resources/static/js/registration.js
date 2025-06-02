function sendUserRegData() {
    const userRegData = {
        login: $('#login').val(),
        password: $('#pwd').val(),
        email: $('#email').val(),
        phoneNumber: $('#phone').val()
    };
    const path = '/api/auth/sign-up';

    const errorContainer = document.querySelector('.error-container');
    const errorListElement = errorContainer.querySelector('.error-list');

    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';

    const errors = [];

    if (!userRegData.login) {
        errors.push("Логин не может быть пустым.");
    }
    if (!userRegData.password) {
        errors.push("Пароль не может быть пустым.");
    }
    if (!userRegData.email) {
        errors.push("Email не может быть пустым.");
    }
    if (!userRegData.phoneNumber) {
        errors.push("Телефон не может быть пустым.");
    }

    if (errors.length > 0) {
        errors.forEach(function (error) {
            const li = document.createElement('li');
            li.textContent = error;
            errorListElement.appendChild(li);
        });
        errorContainer.style.display = 'block';
        return;
    }

    $.ajax({
        url: path,
        type: 'POST',
        contentType: 'application/json',
        data: JSON.stringify(userRegData),
        success: function (response) {
            window.location.href = "/";
        },
        error: function (xhr) {
            const responseJson = JSON.parse(xhr.responseText);
            console.log(responseJson);

            // Очищаем список ошибок
            errorListElement.innerHTML = '';

            // Если есть ошибки валидации полей
            if (responseJson.errors) {
                Object.entries(responseJson.errors).forEach(([field, messages]) => {
                    messages.forEach(message => {
                        const li = document.createElement('li');
                        li.textContent = message;
                        errorListElement.appendChild(li);
                    });
                });
            }
            // Если есть общее сообщение об ошибке
            else if (responseJson.message) {
                const li = document.createElement('li');
                li.textContent = responseJson.message;
                errorListElement.appendChild(li);
            }

            errorContainer.style.display = 'block';
        }
    });
}