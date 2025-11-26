// static/js/cart.js

const CART_STORAGE_KEY = 'cartItems';

function getCartItems() {
    try {
        const raw = localStorage.getItem(CART_STORAGE_KEY);
        if (!raw) return [];
        const parsed = JSON.parse(raw);
        return Array.isArray(parsed) ? parsed : [];
    } catch (e) {
        console.warn('Cannot parse cart items', e);
        return [];
    }
}

function saveCartItems(items) {
    localStorage.setItem(CART_STORAGE_KEY, JSON.stringify(items));
}

function addToCart(product) {
    const items = getCartItems();
    const existing = items.find(it => it.id === product.id);
    if (existing) {
        existing.quantity = (existing.quantity || 0) + 1;
    } else {
        items.push({
            id: product.id,
            name: product.name,
            price: product.basePrice,
            imageUrl: product.imageUrl,
            category: product.category,
            quantity: 1
        });
    }
    saveCartItems(items);
    updateCartCount();
}

function getCartCount() {
    return getCartItems().reduce((sum, it) => sum + (it.quantity || 0), 0);
}

function updateCartCount() {
    const el = document.getElementById('cartCount');
    if (el) {
        el.textContent = getCartCount();
    }
}

// экспортируем в глобальную область
window.cartApi = {
    getCartItems,
    saveCartItems,
    addToCart,
    getCartCount,
    updateCartCount
};

// при загрузке любой страницы сразу обновляем счётчик
document.addEventListener('DOMContentLoaded', updateCartCount);
