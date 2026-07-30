document.querySelectorAll('[data-confirm]').forEach(link => {
  link.addEventListener('click', event => {
    if (!confirm(link.dataset.confirm)) {
      event.preventDefault();
    }
  });
});

function validateLogin(form) {
  return form.email.value.trim() !== '' && form.password.value.trim() !== '';
}
