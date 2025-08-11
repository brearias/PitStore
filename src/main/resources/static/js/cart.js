(function () {
  // Evita inicializar dos veces si el script se cargara duplicado por error
  if (window.__CartInit__) return;
  window.__CartInit__ = true;

  const KEY = "pit_cart";

  function read() {
    try { return JSON.parse(sessionStorage.getItem(KEY) || "[]"); }
    catch { return []; }
  }

  function write(cart) {
    sessionStorage.setItem(KEY, JSON.stringify(cart));
    updateBadge(cart);
  }

  function updateBadge(cart = read()) {
    const b = document.getElementById("cart-count");
    if (!b) return;
    const total = cart.reduce((a, it) => a + (Number(it.cantidad) || 0), 0);
    b.textContent = total;
  }

  function addItem(item) {
    const cart = read();
    const i = cart.findIndex(p => p.id === item.id);
    if (i >= 0) cart[i].cantidad += item.cantidad;
    else cart.push(item);
    write(cart);
    toast("Producto agregado al carrito.");
    document.dispatchEvent(new CustomEvent("cart:added", { detail: item }));
  }

  function updateQty(id, qty) {
    const cart = read();
    const i = cart.findIndex(p => p.id === id);
    if (i >= 0) {
      cart[i].cantidad = Math.max(1, Number(qty) || 1);
      write(cart);
    }
  }

  function removeItem(id) { write(read().filter(p => p.id !== id)); }
  function clearCart() { write([]); }
  function getCart() { return read(); }

  function toast(msg) {
    let holder = document.getElementById("toast-holder");
    if (!holder) {
      holder = document.createElement("div");
      holder.id = "toast-holder";
      holder.style.position = "fixed";
      holder.style.right = "16px";
      holder.style.bottom = "16px";
      holder.style.zIndex = 9999;
      document.body.appendChild(holder);
    }
    const t = document.createElement("div");
    t.textContent = msg;
    t.style.background = "rgba(0,0,0,.85)";
    t.style.color = "#fff";
    t.style.padding = "10px 14px";
    t.style.marginTop = "8px";
    t.style.borderRadius = "8px";
    t.style.fontSize = "14px";
    holder.appendChild(t);
    setTimeout(() => t.remove(), 1800);
  }

  // ÚNICO listener global para "Agregar"
  document.addEventListener("click", function (e) {
    const btn = e.target.closest(".btn-add-cart");
    if (!btn) return;

    // Evita navegación si está dentro de <a>
    const a = e.target.closest("a");
    if (a) e.preventDefault();

    const { id, nombre, precio, img } = btn.dataset;
    if (!id || !nombre || !precio) return;

    addItem({
      id: String(id),
      nombre: String(nombre),
      precio: Number(precio) || 0,
      img: img || "",
      cantidad: 1
    });
  });

  // Export público
  window.Cart = { addItem, updateQty, removeItem, clearCart, getCart, updateBadge };

  // === Badge inmediato en cualquier página ===
  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", () => updateBadge());
  } else {
    // Si el DOM ya está listo cuando se carga este script
    updateBadge();
  }
})();
