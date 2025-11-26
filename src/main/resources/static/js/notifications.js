(function () {
    const STORAGE_KEY = 'currentCustomer';

    function getCurrentCustomer() {
        try {
            const raw = localStorage.getItem(STORAGE_KEY);
            if (!raw) return null;
            return JSON.parse(raw);
        } catch (e) {
            console.warn('Cannot parse currentCustomer from localStorage', e);
            return null;
        }
    }

    async function loadNotificationCount() {
        const customer = getCurrentCustomer();
        if (!customer) return; // не авторизован — не показываем колокольчик

        const bell = document.getElementById('notifBell');
        const countEl = document.getElementById('notifCount');
        if (!bell || !countEl) return;

        try {
            const resp = await fetch('/api/notifications?customerId=' + encodeURIComponent(customer.id));
            if (!resp.ok) return;

            const data = await resp.json();
            const list = Array.isArray(data) ? data : [];

            if (list.length === 0) {
                bell.style.display = 'none';
                return;
            }

            const now = Date.now();
            const NEW_MS = 24 * 60 * 60 * 1000; // за последние 24 часа считаем "новыми"

            const newCount = list.filter(n => {
                if (!n.createdAt) return false;
                const d = new Date(n.createdAt);
                if (isNaN(d)) return false;
                return (now - d.getTime()) <= NEW_MS;
            }).length;

            const showCount = newCount || list.length;

            bell.style.display = 'inline-flex';
            countEl.textContent = showCount;
        } catch (e) {
            console.error('Cannot load notifications', e);
        }
    }

    document.addEventListener('DOMContentLoaded', loadNotificationCount);
})();
