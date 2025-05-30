// Получаем CSRF токен и заголовок из meta тегов
const token = $("meta[name='_csrf']").attr("content");
const header = $("meta[name='_csrf_header']").attr("content");

function sendNewUserData() {
    const changedUserData = {
        login: $('#login').val(),
        email: $('#email').val(),
        phoneNumber: $('#phone_number').val()
    };

    const path = '/api/users/edit';

    const errorContainer = document.getElementById('edit-error-container');
    const errorListElement = errorContainer.querySelector('.error-list');
    const successMessage = document.getElementById('successMessageUserData');
    successMessage.textContent = "";

    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';

    const errors = [];

    if (!changedUserData.login) {
        errors.push("Логин не может быть пустым.");
    }
    if (!changedUserData.email) {
        errors.push("Email не может быть пустым.");
    }
    if (!changedUserData.phoneNumber) {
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

    const headers = {};
    headers[header] = token;

    $.ajax({
        url: path,
        type: 'PUT',
        contentType: 'application/json',
        headers: headers,
        data: JSON.stringify(changedUserData),
        success: function () {
            successMessage.style.display = 'block';
            successMessage.textContent = "Данные успешно обновлены!";

        },
        error: function (xhr) {
            try {
                const responseJson = JSON.parse(xhr.responseText);

                if (responseJson && responseJson.errors) {
                    Object.entries(responseJson.errors).forEach(([field, messages]) => {
                        messages.forEach(function (message) {
                            const li = document.createElement('li');
                            li.textContent = `${field}: ${message}`;
                            errorListElement.appendChild(li);
                        });
                    });
                } else {
                    const li = document.createElement('li');
                    li.textContent = responseJson.message || "Произошла ошибка при обработке запроса";
                    errorListElement.appendChild(li);
                }
            } catch (e) {
                console.error('Error parsing response:', e);
                const li = document.createElement('li');
                li.textContent = "Произошла ошибка при обработке запроса";
                errorListElement.appendChild(li);
            }

            errorContainer.style.display = 'block';
        }
    });
}

function uploadNewPhoto() {
    const formData = new FormData(document.getElementById('uploadForm'));
    const path = '/api/users/edit/upload';
    console.log(path);
    const errorContainer = document.querySelector('.error-container');
    const errorListElement = errorContainer.querySelector('.error-list');

    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';
    const errors = [];
    const imageFile = formData.get('image');
    if (!imageFile || imageFile.size === 0) {
        errors.push("Фотография не выбрана!");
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

    const headers = {};
    headers[header] = token;

    $.ajax({
        url: path,
        type: 'POST',
        data: formData,
        headers: headers,
        processData: false,
        contentType: false,
        success: function (response) {
            if (response && response.message) {
                const successMessage = document.getElementById('successMessageUserPhoto');
                successMessage.style.display = 'block';
                successMessage.textContent = response.message;
            }
        },
        error: function (xhr) {
            try {
                const responseJson = JSON.parse(xhr.responseText);
                console.log(responseJson);

                const errorList = responseJson.error.split(", ");
                console.log(errorList);
                errorList.forEach(function (error) {
                    const li = document.createElement('li');
                    li.textContent = error;
                    errorListElement.appendChild(li);
                });
            } catch (e) {
                console.error('Error parsing response:', e);
                const li = document.createElement('li');
                li.textContent = "Произошла ошибка при обработке запроса";
                errorListElement.appendChild(li);
            }

            errorContainer.style.display = 'block';
        }
    });
}

function sendNewPasswordData() {
    const changedPasswordData = {
        oldPassword: $('#old_pwd').val(),
        newPassword: $('#new_pwd').val(),
        repeatPassword: $('#new_pwd_rep').val()
    };

    const path = '/profile/edit/password';
    console.log(changedPasswordData);
    console.log(path);

    const errorContainer = document.getElementById('password-error-container');
    const errorListElement = errorContainer.querySelector('.error-list');

    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';

    const errors = [];

    if (!changedPasswordData.oldPassword) {
        errors.push("Старый пароль не может быть пустым.");
    }
    if (!changedPasswordData.newPassword || !changedPasswordData.repeatPassword) {
        errors.push("Новый пароль не может быть пустым.");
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

    const headers = {};
    headers[header] = token;

    $.ajax({
        url: path,
        type: 'PUT',
        contentType: 'application/json',
        headers: headers,
        data: JSON.stringify(changedPasswordData),
        success: function (response) {
            if (response && response.message) {
                const successMessage = document.getElementById('successMessageUserPasswordData');
                successMessage.style.display = 'block';
                successMessage.textContent = response.message;
            }
        },
        error: function (xhr) {
            try {
                const responseJson = JSON.parse(xhr.responseText);
                console.log(responseJson);

                const errorList = responseJson.error.split(", ");
                console.log(errorList);
                errorList.forEach(function (error) {
                    const li = document.createElement('li');
                    li.textContent = error;
                    errorListElement.appendChild(li);
                });
            } catch (e) {
                console.error('Error parsing response:', e);
                const li = document.createElement('li');
                li.textContent = "Произошла ошибка при обработке запроса";
                errorListElement.appendChild(li);
            }

            errorContainer.style.display = 'block';
        }
    });
}


function deleteUser() {
    const path = '/api/users/delete';
    const errorContainer = document.querySelector('.error-container');
    const errorListElement = errorContainer.querySelector('.error-list');

    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';
    const headers = {};
    headers[header] = token;

    $.ajax({
        url: path,
        type: 'POST',
        headers: headers,
        processData: false,
        contentType: false,
        success: function () {
            $.ajax({
                url: "/logout",
                type: 'POST',
                headers: headers,
                processData: false,
                contentType: false,
                success: function () {
                    window.location.href = '/';
                }
            });
        },
        error: function (xhr) {
            try {
                const responseJson = JSON.parse(xhr.responseText);

                if (responseJson && responseJson.message) {
                    const li = document.createElement('li');
                    li.textContent = responseJson.message;
                    errorListElement.appendChild(li);
                } else {
                    const li = document.createElement('li');
                    li.textContent = "Произошла ошибка при удалении аккаунта";
                    errorListElement.appendChild(li);
                }
            } catch (e) {
                console.error('Error parsing response:', e);
                const li = document.createElement('li');
                li.textContent = "Произошла ошибка при обработке запроса";
                errorListElement.appendChild(li);
            }

            errorContainer.style.display = 'block';
        }
    });
}
