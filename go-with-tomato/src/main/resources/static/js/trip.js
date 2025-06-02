const token = $("meta[name='_csrf']").attr("content");
const header = $("meta[name='_csrf_header']").attr("content");
const headers = {};
headers[header] = token;
const tripId = document.getElementById('tripId').value;

function takePlace() {

    const path = '/api/trips/take/' + tripId

    $.ajax({
        url: path,
        type: 'POST',
        headers: headers,
        contentType: 'application/json',
        success: function () {
            window.location.reload();
        },
        error: function (xhr, status, error) {
            console.error('Ошибка:', status, error);
        }

    })
}

function cancelBooking() {

    $.ajax({
        url: `/api/trips/cancel/${tripId}`,
        type: 'POST',
        headers: headers,
        contentType: 'application/json',
        success: function () {
            window.location.reload();
        },
        error: function (xhr) {
            alert(xhr.responseJSON?.message || 'Произошла ошибка при отмене бронирования');
        }
    });
}

function sendPutMethod() {

    $.ajax({
        url: `/api/trips/owner/cancel/${tripId}`,
        type: 'POST',
        headers: headers,
        contentType: 'application/json',
        success: function () {
            window.location.reload();
        },
        error: function (xhr) {
            alert(xhr.responseJSON?.message || 'Произошла ошибка при отмене поездки');
        }
    });
}

function sendFeedback() {
    window.location.href='/reviews/trip/' + tripId
}