const API_URL = '/api/products';

let products = [];

async function loadProducts() {
    try {
        const response = await fetch(API_URL);
        products = await response.json();
        renderTable();
        updateStats();
    } catch (error) {
        console.error('Error loading products:', error);
    }
}

function renderTable() {
    const container = document.getElementById('productTable');
    if (products.length === 0) {
        container.innerHTML = '<div class="empty">No products yet. Add one above!</div>';
        return;
    }

    const rows = products.map(p => {
        const total = (p.quantity * p.price).toFixed(2);
        const badgeClass = getBadgeClass(p.category);
        return `
            <tr>
                <td>#${p.id}</td>
                <td><strong>${escapeHtml(p.name)}</strong></td>
                <td><span class="badge ${badgeClass}">${escapeHtml(p.category)}</span></td>
                <td>${p.quantity}</td>
                <td>$${p.price.toFixed(2)}</td>
                <td>$${total}</td>
                <td>
                    <button onclick="deleteProduct(${p.id})" style="background:#e74c3c;padding:6px 12px;font-size:12px;">Delete</button>
                </td>
            </tr>
        `;
    }).join('');

    container.innerHTML = `
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Qty</th>
                    <th>Price</th>
                    <th>Total</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>${rows}</tbody>
        </table>
    `;
}

function getBadgeClass(category) {
    const cat = category.toLowerCase();
    if (cat.includes('electronics')) return 'badge-electronics';
    if (cat.includes('furniture')) return 'badge-furniture';
    return 'badge-office';
}

function updateStats() {
    const total = products.length;
    const value = products.reduce((sum, p) => sum + (p.quantity * p.price), 0);
    const categories = new Set(products.map(p => p.category)).size;

    document.getElementById('stat-total').textContent = total;
    document.getElementById('stat-value').textContent = '$' + value.toFixed(2);
    document.getElementById('stat-categories').textContent = categories;
}

async function addProduct(event) {
    event.preventDefault();
    const messageDiv = document.getElementById('formMessage');
    messageDiv.innerHTML = '';

    const product = {
        name: document.getElementById('name').value.trim(),
        category: document.getElementById('category').value.trim(),
        quantity: parseInt(document.getElementById('quantity').value),
        price: parseFloat(document.getElementById('price').value)
    };

    try {
        const response = await fetch(API_URL, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(product)
        });

        if (response.ok) {
            messageDiv.innerHTML = '<div class="success">✅ Product added successfully!</div>';
            document.getElementById('productForm').reset();
            await loadProducts();
        } else if (response.status === 400) {
            messageDiv.innerHTML = '<div class="error">❌ Validation failed. Check your inputs.</div>';
        } else {
            messageDiv.innerHTML = '<div class="error">❌ Failed to add product.</div>';
        }
    } catch (error) {
        messageDiv.innerHTML = '<div class="error">❌ Network error.</div>';
    }
}

async function deleteProduct(id) {
    if (!confirm('Are you sure you want to delete this product?')) return;

    try {
        const response = await fetch(`${API_URL}/${id}`, { method: 'DELETE' });
        if (response.ok || response.status === 204) {
            await loadProducts();
        }
    } catch (error) {
        console.error('Error deleting product:', error);
    }
}

function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

document.getElementById('productForm').addEventListener('submit', addProduct);

// Load on startup
loadProducts();
