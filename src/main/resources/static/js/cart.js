document.addEventListener('DOMContentLoaded', () => {
    loadCartItems();
});

// Cargar y mostrar los ítems del carrito
function loadCartItems() {
    const cart = getCart(); // Función de main.js
    const cartItemsContainer = document.getElementById('cart-items');
    const cartTotalElement = document.getElementById('cart-total');
    let total = 0;

    cartItemsContainer.innerHTML = ''; // Limpiar el contenedor

    if (cart.length === 0) {
        cartItemsContainer.innerHTML = '<p class="text-center">Tu carrito está vacío.</p>';
        cartTotalElement.textContent = '0.00';
        document.getElementById('checkout-btn').disabled = true;
        return;
    }

    cart.forEach(item => {
        const itemTotal = item.price * item.quantity;
        total += itemTotal;

        const cartItemDiv = document.createElement('div');
        cartItemDiv.classList.add('cart-item', 'd-flex', 'align-items-center', 'mb-3', 'p-3', 'border', 'rounded');
        cartItemDiv.innerHTML = `
            <img src="${item.image}" alt="${item.name}" class="cart-item-img me-3 rounded">
            <div class="flex-grow-1">
                <h5 class="mb-1">${item.name}</h5>
                <p class="mb-1 text-muted">Talla: ${item.size}</p>
                <p class="mb-1">Precio: S/ ${item.price.toFixed(2)}</p>
                <div class="d-flex align-items-center">
                    <label for="quantity-${item.id}-${item.size}" class="form-label me-2 mb-0">Cantidad:</label>
                    <input type="number" id="quantity-${item.id}-${item.size}" class="form-control quantity-input" value="${item.quantity}" min="1" data-item-id="${item.id}" data-item-size="${item.size}">
                </div>
            </div>
            <div class="text-end">
                <p class="mb-1 fw-bold">Subtotal: S/ <span class="item-subtotal">${itemTotal.toFixed(2)}</span></p>
                <button class="btn btn-danger btn-sm remove-item-btn" data-item-id="${item.id}" data-item-size="${item.size}">Eliminar</button>
            </div>
        `;
        cartItemsContainer.appendChild(cartItemDiv);
    });

    cartTotalElement.textContent = total.toFixed(2);
    document.getElementById('checkout-btn').disabled = false;

    // Añadir event listeners a los botones de eliminar y a los inputs de cantidad
    document.querySelectorAll('.remove-item-btn').forEach(button => {
        button.addEventListener('click', removeItemFromCart);
    });

    document.querySelectorAll('.quantity-input').forEach(input => {
        input.addEventListener('change', updateItemQuantity);
    });
}

// Eliminar un ítem del carrito
function removeItemFromCart(event) {
    const itemId = event.target.dataset.itemId;
    const itemSize = event.target.dataset.itemSize;
    let cart = getCart();
    cart = cart.filter(item => !(item.id == itemId && item.size == itemSize));
    saveCart(cart);
    loadCartItems(); // Volver a cargar el carrito para actualizar la vista
}

// Actualizar cantidad de un ítem en el carrito
function updateItemQuantity(event) {
    const itemId = event.target.dataset.itemId;
    const itemSize = event.target.dataset.itemSize;
    const newQuantity = parseInt(event.target.value);

    if (newQuantity < 1) {
        alert("La cantidad no puede ser menor a 1. Si desea eliminar el producto, use el botón 'Eliminar'.");
        event.target.value = 1; // Restaurar a 1
        return;
    }

    let cart = getCart();
    const itemIndex = cart.findIndex(item => item.id == itemId && item.size == itemSize);

    if (itemIndex > -1) {
        cart[itemIndex].quantity = newQuantity;
        saveCart(cart);
        loadCartItems(); // Volver a cargar para recalcular subtotales y total
    }
}

// Redirigir al checkout
document.getElementById('checkout-btn').addEventListener('click', () => {
    const cart = getCart();
    if (cart.length > 0) {
        window.location.href = '/checkout';
    } else {
        alert('Tu carrito está vacío. Añade productos para proceder al pago.');
    }
});