const token = $("meta[name='_csrf']").attr("content");
const header = $("meta[name='_csrf_header']").attr("content");
function createTrip() {

        const tripData = {
            tripDateTime: $('#tripDateTime').val(),
            availableSeats: $('#availableSeats').val(),
            price: parseFloat($('#price').val())
        };
        const routeId = $('#routeId').val();
        const path = '/api/trips/' + routeId;
        console.log(path);
        const errorContainer = document.querySelector('.error-container');
        const errorListElement = errorContainer.querySelector('.error-list');

        errorListElement.innerHTML = '';
        errorContainer.style.display = 'none';

        const headers = {};
        headers[header] = token;
        $.ajax({
            url: path,
            headers: headers,
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(tripData),
            success: function (response) {
                if (response) {
                    console.log(response)
                    window.location.href = '/trips/' + response;
                }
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