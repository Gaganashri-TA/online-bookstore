// Mobile menu toggle
document.querySelector('.hamburger')?.addEventListener('click', () => {
    document.querySelector('.nav-links')?.classList.toggle('active');
});

// Form validation for registration
document.getElementById('registerForm')?.addEventListener('submit', (e) => {
    const password = document.getElementById('password')?.value;
    const confirm = document.getElementById('confirmPassword')?.value;
    if (password !== confirm) {
        e.preventDefault();
        alert('Passwords do not match');
    }
});