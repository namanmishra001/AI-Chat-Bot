(function () {
  var path = location.pathname;
  var current = document.querySelectorAll('[data-nav]');
  for (var i = 0; i < current.length; i++) {
    var href = current[i].getAttribute('href') || '';
    if (!href) continue;

    var normalizedHref = href;
    if (normalizedHref.endsWith('index.html')) normalizedHref = normalizedHref.replace(/index\.html$/, '');

    if (normalizedHref === '/' && (path === '/' || path === '/index.html')) {
      current[i].setAttribute('aria-current', 'page');
    } else if (normalizedHref !== '/' && path.startsWith(normalizedHref)) {
      current[i].setAttribute('aria-current', 'page');
    }
  }
})();
