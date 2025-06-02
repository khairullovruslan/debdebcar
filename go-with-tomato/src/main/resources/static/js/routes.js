document.addEventListener('DOMContentLoaded', function() {
    const routeCards = document.querySelectorAll('.route-card');

    routeCards.forEach(card => {
        card.addEventListener('click', function(event) {
            const routeId = this.querySelector('#id');
            window.location.href = '/trips/create/' + routeId.value;
        });
    });
});
