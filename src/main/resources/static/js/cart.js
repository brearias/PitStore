// /js/cart.js
(function () {
  // Evita inicializar dos veces si el script se cargara duplicado
  if (window.__CartInit__) return;
  window.__CartInit__ = true;

  const KEY = "pit_cart";

  // --- Migración: si había datos en sessionStorage, pásalos a localStorage una sola vez ---
  try {
    const legacy = sessionStorage.getItem(KEY);
    if (legacy && !localStorage.getItem(KEY)) {
      localStorage.setItem(KEY, legacy);
    }
  } catch (e) {}

  function readCart() {
    try {
      const raw = localStorage.getItem(KEY);
      const arr = raw ? JSON.parse(raw) : [];
      return Array.isArray(arr) ? arr.map(it => ({
        id: Number(it.id),                             // normaliza a número
        nombre: String(it.nombre || ""),
        precio: Number(it.precio) || 0,
        img: String(it.img || ""),
        cantidad: Number(it.cantidad) || 1
      })) : [];
    } catch (e) {
      return [];
    }
  }

  function writeCart(cart) {
    localStorage.setItem(KEY, JSON.stringify(cart));
    updateBadge(cart);
    // Notifica a otras vistas / scripts
    window.dispatchEvent(new CustomEvent("cart:updated"));
  }

  function updateBadge(cart = readCart()) {
    const b = document.getElementById("cart-count");
    if (!b) return;
    const total = cart.reduce((a, it) => a + (Number(it.cantidad) || 0), 0);
    b.textContent = total;
  }

  function addItem(item) {
    const cart = readCart();
    const id = Number(item.id);
    const idx = cart.findIndex(p => Number(p.id) === id);
    if (idx >= 0) {
      cart[idx].cantidad = Number(cart[idx].cantidad || 0) + (Number(item.cantidad) || 1);
    } else {
      cart.push({
        id,
        nombre: String(item.nombre || ""),
        precio: Number(item.precio) || 0,
        img: String(item.img || ""),
        cantidad: Number(item.cantidad) || 1
      });
    }
    writeCart(cart);
    toast("Producto agregado al carrito.");
    document.dispatchEvent(new CustomEvent("cart:added", { detail: item }));
  }

  function updateQty(id, qty) {
    const cart = readCart();
    const idx = cart.findIndex(p => Number(p.id) === Number(id));
    if (idx >= 0) {
      cart[idx].cantidad = Math.max(1, Number(qty) || 1);
      writeCart(cart);
    }
  }

  function removeItem(id) {
    const cart = readCart().filter(p => Number(p.id) !== Number(id));
    writeCart(cart);
  }

  function clearCart() {
    writeCart([]);
  }

  function getCart() {
    return readCart();
  }

  function currency(n) {
    return new Intl.NumberFormat("es-CR", { style: "currency", currency: "CRC" }).format(Number(n) || 0);
  }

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
    setTimeout(() => { if (t.parentNode) holder.removeChild(t); }, 1800);
  }

  // === Listener global ÚNICO para botones .btn-add-cart en cualquier página ===
  document.addEventListener("click", function (e) {
    const btn = e.target.closest(".btn-add-cart");
    if (!btn) return;

    // Si está dentro de <a>, evita navegación
    const a = e.target.closest("a");
    if (a) e.preventDefault();

    const { id, nombre, precio, img } = btn.dataset;
    if (!id || !nombre || !precio) return;
    addItem({
      id: Number(id),                // importante: numérico
      nombre: String(nombre),
      precio: Number(precio) || 0,
      img: img || "",
      cantidad: 1
    });
  });

  // Exponer API pública
  window.Cart = { addItem, updateQty, removeItem, clearCart, getCart, updateBadge, currency };

  // Badge inmediato al cargar
  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", () => updateBadge());
  } else {
    updateBadge();
  }

  // Sincronizar badge si cambia el storage (otra pestaña/vista)
  window.addEventListener("storage", (e) => {
    if (e.key === KEY) updateBadge();
  });
  window.addEventListener("cart:updated", () => updateBadge());
})();
