(function () {
  'use strict';

  // Ask for confirmation before submitting any form marked with data-confirm.
  document.addEventListener('submit', function (event) {
    var form = event.target;
    var message = form && form.getAttribute ? form.getAttribute('data-confirm') : null;

    if (message && !window.confirm(message)) {
      event.preventDefault();
    }
  });

  // Loading state: show a spinner and block double-submits once a form is really submitting.
  document.addEventListener('submit', function (event) {
    if (event.defaultPrevented) { return; }
    var btn = event.submitter;
    if (!btn || !btn.classList || !btn.classList.contains('btn')) { return; }
    setTimeout(function () { btn.classList.add('is-loading'); btn.setAttribute('aria-busy', 'true'); }, 0);
  });
  window.addEventListener('pageshow', function () {
    var busy = document.querySelectorAll('.is-loading');
    for (var i = 0; i < busy.length; i++) { busy[i].classList.remove('is-loading'); busy[i].removeAttribute('aria-busy'); }
  });

  // Close open header dropdowns on outside click or Escape.
  function closeDropdowns(except) {
    var open = document.querySelectorAll('details.cf-dropdown[open]');
    for (var i = 0; i < open.length; i++) {
      if (open[i] !== except) {
        open[i].removeAttribute('open');
      }
    }
  }

  document.addEventListener('click', function (event) {
    var inside = event.target.closest ? event.target.closest('details.cf-dropdown') : null;
    closeDropdowns(inside);
  });

  document.addEventListener('keydown', function (event) {
    if (event.key === 'Escape') {
      closeDropdowns(null);
    }
  });
})();
