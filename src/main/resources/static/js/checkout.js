document.addEventListener('DOMContentLoaded', () => {
    displayCheckoutSummary();
    setupPaymentMethodListeners();
    document.getElementById('checkout-form').addEventListener('submit', handleCheckoutSubmit);
});

// Mostrar resumen de la compra en el checkout
function displayCheckoutSummary() {
    const cart = getCart(); // Función de main.js
    const summaryList = document.getElementById('checkout-summary-list');
    const summaryTotalElement = document.getElementById('checkout-summary-total');
    let total = 0;

    summaryList.innerHTML = '';

    if (cart.length === 0) {
        summaryList.innerHTML = '<li class="list-group-item text-center">No hay productos en el carrito para procesar.</li>';
        summaryTotalElement.textContent = '0.00';
        document.getElementById('confirm-purchase-btn').disabled = true;
        return;
    }

    cart.forEach(item => {
        const itemTotal = item.price * item.quantity;
        total += itemTotal;
        const listItem = document.createElement('li');
        listItem.classList.add('list-group-item', 'd-flex', 'justify-content-between', 'align-items-center');
        listItem.innerHTML = `
            <div>
                ${item.name} (${item.size}) x ${item.quantity}
            </div>
            <span class="fw-bold">S/ ${itemTotal.toFixed(2)}</span>
        `;
        summaryList.appendChild(listItem);
    });

    summaryTotalElement.textContent = total.toFixed(2);
    document.getElementById('confirm-purchase-btn').disabled = false;
}

// Configurar listeners para mostrar/ocultar campos según el método de pago
function setupPaymentMethodListeners() {
    const paymentMethodRadios = document.querySelectorAll('input[name="paymentMethod"]');
    const creditCardFields = document.getElementById('creditCardFields');
    const paypalFields = document.getElementById('paypalFields');
    const yapePlinFields = document.getElementById('yapePlinFields');

    paymentMethodRadios.forEach(radio => {
        radio.addEventListener('change', function() {
            creditCardFields.style.display = 'none';
            paypalFields.style.display = 'none';
            yapePlinFields.style.display = 'none';

            if (this.value === 'creditCard') {
                creditCardFields.style.display = 'block';
            } else if (this.value === 'paypal') {
                paypalFields.style.display = 'block';
            } else if (this.value === 'yapePlin') {
                yapePlinFields.style.display = 'block';
            }
        });
    });

    // Asegurar que el método de pago inicial muestre los campos correctos
    const initialPaymentMethod = document.querySelector('input[name="paymentMethod"]:checked');
    if (initialPaymentMethod) {
        if (initialPaymentMethod.value === 'creditCard') {
            creditCardFields.style.display = 'block';
        } else if (initialPaymentMethod.value === 'paypal') {
            paypalFields.style.display = 'block';
        } else if (initialPaymentMethod.value === 'yapePlin') {
            yapePlinFields.style.display = 'block';
        }
    }
}

// Manejar el envío del formulario de checkout
function handleCheckoutSubmit(event) {
    event.preventDefault(); // Evitar el envío normal del formulario

    const form = event.target;
    if (!form.checkValidity()) {
        form.classList.add('was-validated');
        alert('Por favor, completa todos los campos requeridos.');
        return;
    }

    const formData = new FormData(form);
    const orderDetails = {};
    for (const [key, value] of formData.entries()) {
        orderDetails[key] = value;
    }

    orderDetails.cart = getCart(); // Incluir los productos del carrito

    console.log("Datos del pedido:", orderDetails);

    alert('¡Pago procesado y compra confirmada! Redirigiendo a la página de confirmación.');


    saveCart([]); 


    window.location.href = '/confirmacion';
}

