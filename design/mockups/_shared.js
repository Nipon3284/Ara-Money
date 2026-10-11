/* Ara Money Desain mockups — kendali pratinjau (hanya artefak desain) */
(function () {
  var frames = function () { return Array.prototype.slice.call(document.querySelectorAll(".frame")); };

  function press(btn, on) { btn.setAttribute("aria-pressed", on ? "true" : "false"); }

  function bindToolbar() {
    var themeBtns = document.querySelectorAll("[data-toggle-theme]");
    var fsBtns = document.querySelectorAll("[data-toggle-fontscale]");
    var widthBtns = document.querySelectorAll("[data-toggle-width]");

    Array.prototype.forEach.call(themeBtns, function (btn) {
      btn.addEventListener("click", function () {
        var value = btn.getAttribute("data-toggle-theme"); // light | dark
        frames().forEach(function (f) { f.setAttribute("data-theme", value); });
        Array.prototype.forEach.call(themeBtns, function (b) { press(b, b === btn); });
      });
    });

    Array.prototype.forEach.call(fsBtns, function (btn) {
      btn.addEventListener("click", function () {
        var value = btn.getAttribute("data-toggle-fontscale"); // 100 | 200
        frames().forEach(function (f) { f.setAttribute("data-fontscale", value); });
        Array.prototype.forEach.call(fsBtns, function (b) { press(b, b === btn); });
      });
    });

    Array.prototype.forEach.call(widthBtns, function (btn) {
      btn.addEventListener("click", function () {
        var value = btn.getAttribute("data-toggle-width"); // 320 | 411
        frames().forEach(function (f) { f.setAttribute("data-width", value); });
        document.querySelectorAll(".frame-label").forEach(function (l) {
          l.textContent = value + "dp · " + l.getAttribute("data-suffix");
        });
        Array.prototype.forEach.call(widthBtns, function (b) { press(b, b === btn); });
      });
    });
  }

  document.addEventListener("DOMContentLoaded", function () {
    bindToolbar();
    applyUrlState();
  });

  /**
   * Izinkan pratinjau terkunci lewat parameter URL agar kondisi tertentu bisa
   * ditinjau/dibagikan langsung: ?theme=dark&fs=200&width=320
   * (hanya memengaruhi tampilan mockup, bukan aplikasi Android).
   */
  function applyUrlState() {
    var params;
    try {
      params = new URLSearchParams(window.location.search || "");
    } catch (e) {
      return;
    }
    var theme = params.get("theme");
    var fs = params.get("fs");
    var width = params.get("width");
    var labelSuffix = "";

    if (theme === "light" || theme === "dark") {
      frames().forEach(function (f) { f.setAttribute("data-theme", theme); });
      document.querySelectorAll('[data-toggle-theme]').forEach(function (b) {
        press(b, b.getAttribute("data-toggle-theme") === theme);
      });
    }
    if (fs === "100" || fs === "200") {
      frames().forEach(function (f) { f.setAttribute("data-fontscale", fs); });
      document.querySelectorAll('[data-toggle-fontscale]').forEach(function (b) {
        press(b, b.getAttribute("data-toggle-fontscale") === fs);
      });
    }
    if (width === "320" || width === "411") {
      frames().forEach(function (f) { f.setAttribute("data-width", width); });
      document.querySelectorAll('[data-toggle-width]').forEach(function (b) {
        press(b, b.getAttribute("data-toggle-width") === width);
      });
      document.querySelectorAll(".frame-label").forEach(function (l) {
        l.textContent = width + "dp · " + l.getAttribute("data-suffix");
      });
    }
  }
})();
