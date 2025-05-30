function checkAuthStatus() {
    fetch('/api/auth/check')
        .then(response => response.json())
        .then(data => {
            const authSection = document.querySelector('.auth-section');
            if (data.authenticated) {
                authSection.innerHTML = `
                    <div class="dropdown">
                        <a href="#" class="dropdown-toggle" data-bs-toggle="dropdown">
                            <i class="fas fa-user"></i> ${data.username}
                        </a>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="/profile"><i class="fas fa-id-card"></i> Личный кабинет</a></li>
                            <li><a class="dropdown-item" href="/profile/routes"><i class="fas fa-route"></i> Мои поездки</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="#" onclick="logout()"><i class="fas fa-sign-out-alt"></i> Выйти</a></li>
                        </ul>
                    </div>
                `;
            } else {
                authSection.innerHTML = `
                    <a href="/auth/login">
                        <i class="fas fa-user"></i> Войти
                    </a>
                `;
            }
        })
        .catch(error => console.error('Error checking auth status:', error));
}

function logout() {
    const token = $("meta[name='_csrf']").attr("content");
    const header = $("meta[name='_csrf_header']").attr("content");
    const headers = {};
    headers[header] = token;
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
}

// Проверяем статус аутентификации при загрузке страницы
document.addEventListener('DOMContentLoaded', checkAuthStatus); 