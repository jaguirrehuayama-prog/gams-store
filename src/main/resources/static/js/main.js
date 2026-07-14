// Función para obtener el carrito del localStorage
function getCart() {
    const cart = localStorage.getItem('cart');
    return cart ? JSON.parse(cart) : [];
}

// Función para guardar el carrito en el localStorage
function saveCart(cart) {
    localStorage.setItem('cart', JSON.stringify(cart));
    updateCartBadge();
}

// Función para añadir un producto al carrito
function addProductToCart(productId, productName, productPrice, productImage, productSize, productQuantity) {
    const cart = getCart();
    const existingItemIndex = cart.findIndex(item => item.id === productId && item.size === productSize);

    if (existingItemIndex > -1) {
        // Si el producto ya existe con la misma talla, actualiza la cantidad
        cart[existingItemIndex].quantity += productQuantity;
    } else {
        // Si no, añade un nuevo producto
        cart.push({
            id: productId,
            name: productName,
            price: productPrice,
            image: productImage,
            size: productSize,
            quantity: productQuantity
        });
    }
    saveCart(cart);
    alert(`${productName} (Talla: ${productSize}, Cantidad: ${productQuantity}) ha sido añadido al carrito.`);
}

// Función para actualizar el contador del carrito en el navbar
function updateCartBadge() {
    const cart = getCart();
    const totalItems = cart.reduce((sum, item) => sum + item.quantity, 0);
    const badge = document.querySelector('.user-icons .badge');
    if (badge) {
        badge.textContent = totalItems;
    }
}

// Inicializar el badge del carrito al cargar la página
document.addEventListener('DOMContentLoaded', () => {
    updateCartBadge();

    // Lógica para abrir el modal de compra (reutilizada de producto.html)
    document.querySelectorAll('.btn-comprar').forEach(button => {
        button.addEventListener('click', function() {
            const productId = this.dataset.id;
            // Aquí deberías cargar la información completa del producto desde el backend
            // Por ahora, usaremos datos de ejemplo o de la página si están disponibles.
            // Para una aplicación real, harías una llamada AJAX para obtener los detalles del producto por ID.
            
            // Ejemplo de cómo obtener info si está en el DOM (menos robusto)
            const productCard = this.closest('.product-card');
            const productName = productCard.querySelector('.product-title').textContent;
            const productPriceText = productCard.querySelector('.price').textContent.replace('S/ ', '');
            const productPrice = parseFloat(productPriceText);
            const productImage = productCard.querySelector('.product-img').src;

            // Rellenar el modal
            document.getElementById("modal-product-img").src = productImage;
            document.getElementById("modal-product-name").textContent = productName;
            // Si tuvieras la marca en el DOM:
            // document.getElementById("modal-product-brand").textContent = productCard.querySelector('.brand').textContent || 'N/A';
            document.getElementById("modal-product-price").textContent = productPrice.toFixed(2);
            document.getElementById("quantity").value = 1;
            document.getElementById("product-size").selectedIndex = 0;
            document.getElementById("delivery-address").value = ""; // Esto es para el modal de compra directa, no para añadir al carrito.

            // Guardar el ID del producto en el botón de confirmar para usarlo después
            document.getElementById('btn-confirmar-compra').dataset.productId = productId;
            document.getElementById('btn-confirmar-compra').dataset.productName = productName;
            document.getElementById('btn-confirmar-compra').dataset.productPrice = productPrice;
            document.getElementById('btn-confirmar-compra').dataset.productImage = productImage;


            const modal = new bootstrap.Modal(document.getElementById("comprarModal"));
            modal.show();
        });
    });

    // Lógica para añadir al carrito desde el modal de compra (botón "Añadir al carrito" del modal)
    document.querySelectorAll('.btn-add-cart').forEach(button => {
      button.addEventListener('click', function() {
        // En este caso, el botón "Añadir al carrito" está fuera del modal en tu HTML actual.
        // Si tuvieras un botón "Añadir al carrito" dentro del modal, la lógica sería similar a btn-confirmar-compra
        
        const productId = this.dataset.id;
        const productCard = this.closest('.product-card');
        const productName = productCard.querySelector('.product-title').textContent;
        const productPriceText = productCard.querySelector('.price').textContent.replace('S/ ', '');
        const productPrice = parseFloat(productPriceText);
        const productImage = productCard.querySelector('.product-img').src;

        // Para añadir al carrito directamente desde la vista de producto, asumimos cantidad 1 y talla 'M' por defecto
        // O podrías hacer que el botón abra el modal y pida talla/cantidad
        addProductToCart(productId, productName, productPrice, productImage, 'M', 1); // Talla y cantidad por defecto
      });
    });


    // Lógica para confirmar compra (dentro del modal)
    document.getElementById("btn-confirmar-compra").addEventListener("click", function () {
        const productId = this.dataset.productId;
        const productName = this.dataset.productName;
        const productPrice = parseFloat(this.dataset.productPrice);
        const productImage = this.dataset.productImage;
        
        const cantidad = parseInt(document.getElementById("quantity").value);
        const talla = document.getElementById("product-size").value;
        const direccion = document.getElementById("delivery-address").value; // Esta dirección es para la compra directa, no para el carrito.

        if (!talla) {
            alert("Por favor, selecciona una talla.");
            return;
        }

        if (cantidad < 1) {
            alert("La cantidad debe ser al menos 1.");
            return;
        }
        
        // Aquí decides si esta "confirmar compra" es para añadir al carrito o para ir directamente al checkout
        // En este ejemplo, la usaremos para añadir al carrito y luego podrías redirigir.
        addProductToCart(productId, productName, productPrice, productImage, talla, cantidad);

        // Opcional: Redirigir al carrito o al checkout inmediatamente después de añadir.
        // window.location.href = '/itemscarrito'; // Si quieres ir al carrito
        // window.location.href = '/checkout'; // Si quieres ir al checkout con el ítem añadido

        const modalElement = document.getElementById("comprarModal");
        const modalInstance = bootstrap.Modal.getInstance(modalElement);
        modalInstance.hide();
    });
});