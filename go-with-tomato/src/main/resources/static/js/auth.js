function checkAuthStatus() {
    fetch('/api/auth/check')
        .then(response => response.json())
        .then(data => {
            const authSection = document.querySelector('.auth-section');
            if (data.authenticated) {
                fetch('/api/auth/check-roles')
                    .then(response => response.json())
                    .then(roleData => {
                        const isAdmin = roleData.roles.includes('ROLE_ADMIN');
                        authSection.innerHTML = `
                            <div class="dropdown">
                                <a href="#" class="dropdown-toggle" data-bs-toggle="dropdown">
                                    <i class="fas fa-user"></i> ${data.username}
                                </a>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="/profile"><i class="fas fa-id-card"></i> Личный кабинет</a></li>
                                    <li><a class="dropdown-item" href="/profile/routes"><i class="fas fa-route"></i> Мои поездки</a></li>
                                    <li><a class="dropdown-item" href="client-chat"><i class="fas fa-route"></i> Техническая поддержка</a></li>
                                    ${isAdmin ? `<li><a class="dropdown-item" href="/moderator-panel"><i class="fas fa-shield-alt"></i> Панель модератора</a></li>` : ''}
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="#" onclick="logout()"><i class="fas fa-sign-out-alt"></i> Выйти</a></li>
                                </ul>
                            </div>
                        `;
                    })
                    .catch(error => console.error('Error checking roles:', error));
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
    const csrfToken = document.querySelector('meta[name="_csrf"]').content;
    const csrfHeader = document.querySelector('meta[name="_csrf_header"]').content;

    fetch('/logout', {
        method: 'POST',
        headers: {
            [csrfHeader]: csrfToken
        }
    }).then(() => {
        window.location.href = '/';
    }).catch(error => {
        console.error('Error during logout:', error);
    });
}

// Проверяем статус аутентификации при загрузке страницы
document.addEventListener('DOMContentLoaded', checkAuthStatus); 