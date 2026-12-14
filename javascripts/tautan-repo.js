// Tautan repositori GitHub (navbar dan menu ponsel) dibuka di tab baru.
// document$ juga terpanggil setelah perpindahan halaman instan.
document$.subscribe(() => {
  document.querySelectorAll("a.md-source").forEach((tautan) => {
    tautan.target = "_blank";
    tautan.rel = "noopener";
  });
});
