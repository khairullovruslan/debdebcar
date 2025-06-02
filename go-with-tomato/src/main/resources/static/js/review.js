const token = $("meta[name='_csrf']").attr("content");
const header = $("meta[name='_csrf_header']").attr("content");
const headers = {};
headers[header] = token;
function sendReview() {

    const reviewData = {
        rating: $('input[name="rating"]:checked').val(),
        reviewText: $('textarea[name="review"]').val()
    };
    console.log('Данные отзыва:', reviewData);

    const tripId = $('#tripId').val();

    const errorContainer = document.getElementById('error-container');
    const errorListElement = errorContainer.querySelector('.error-list');


    errorListElement.innerHTML = '';
    errorContainer.style.display = 'none';

    const errors = [];

    if (!reviewData.rating) {
        errors.push("Поставьте балл от 1 до 5.");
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



    const path = '/api/reviews/create/trip/' + tripId
    $.ajax({
        url: path,
        type: 'POST',
        headers: headers,
        contentType: 'application/json',
        data: JSON.stringify(reviewData),
        success: function () {
            window.location.reload();
        },
        error: function (xhr) {
            console.log("ощиииибка")
            const responseJson = JSON.parse(xhr.responseText);
            console.log(responseJson);

            errorListElement.innerHTML = '';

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