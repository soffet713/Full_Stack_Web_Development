const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

/*
window.onload = function () {
    // fetch id parameter's value from window url
    const urlParams = new URLSearchParams(window.location.search)
    const productId = urlParams.get("id")

    fetchProductFromAPI(productId)
}

async function fetchProductFromAPI(productId) {
    try {
        const apiResponse = await fetch(`${PRODUCTS_API_URL}/${productId}`)
        if (!apiResponse.ok) {
            alert(`Error fetching product with ${productId} from API`)
        }
        await apiResponse.json().then(
            product => {
                displayProduct(product)
            }
        )
    } catch (error) {
        alert("Error fetching product from API")
    }
}

function displayProduct(product) {
    const productContainer = document.getElementById("productDetailsContainer")
    productContainer.innerHTML = ""

    const productElement = document.createElement("div")
    productElement.classList.add("product-card")
    productElement.innerHTML = `
        <div class="product-detail-card">
            <img src="${product.image}" alt="${product.title}">
            <h2>${product.title}</h2>
            <p><strong>Price:</strong> $ ${product.price.toFixed(2)}</p>
            <p><strong>Description:</strong> ${product.description}</p>
            <p><strong>Category:</strong> ${product.category}</p>
            <p><strong>Rating:</strong> ${product.rating.rate} (Count: ${product.rating.count})</p>
            <section class="product-card-buttons-container">
                <button class="product-card-button edit-product-button" onclick="editProductById(${product.id})" type="button">
                    ✏️
                </button>
                <button class="product-card-button delete-product-button" onclick="deleteProductById(${product.id})" type="button">
                    🗑️
                </button>
            </section>
        </div>
    `
    productContainer.appendChild(productElement)
}
*/

// Main function to handle all AJAX requests
function ajaxRequest(url, method, data) {
    return $.ajax({
        url: url,
        method: method,
        contentType: 'application/json',
        data: data ? JSON.stringify(data) : undefined
    });
}

function fetchProducts() {
    ajaxRequest('http://localhost:8080/api/v1/products', 'GET')
        .done(function(products) {
            var productContainer = $('#productContainer');
            productContainer.empty();
            var productCards = $.map(products, function(product) {
                return `
                    <div class="product-card">
                        <img src="${product.image}" alt="${product.title}">
                        <a href="product/${product.id}">${product.title}</a>
                        <p>$${product.price.toFixed(2)} Rating: ${product.rating.rate}</p>
                    </div>
                `;
            }).join('');
            productContainer.html(productCards);
        })
        .fail(function(xhr) {
            handleError(xhr, 'fetch');
        });
}
fetchProducts(); // Call this function on page load

function fetchProductById() {
    const urlParts = window.location.pathname.split('/');
    const productId = urlParts[urlParts.length - 1];

    if (productId) {
        ajaxRequest('http://localhost:8080/api/v1/products/' + productId, 'GET')
            .done(function(product) {
                // Dynamically build the HTML content
                var productDetailsHtml = `
                    <div class="product-detail-card">
                        <img src="${product.image}" alt="${product.title}">
                        <h2>${product.title}</h2>
                        <p><strong>Price:</strong> $ ${product.price.toFixed(2)}</p>
                        <p><strong>Description:</strong> ${product.description}</p>
                        <p><strong>Category:</strong> ${product.category}</p>
                        <p><strong>Rating:</strong> ${product.rating.rate} (Count: ${product.rating.count})</p>
                        <nav>
                            <a href="#" class="button edit-product-button" onclick="editProductById(${product.id})">✏️</a>
                            <a href="#" class="button delete-product-button" onclick="deleteProductById(${product.id})">🗑️</a>
                        </nav>
                    </div>
                `;

                // Insert the dynamically created HTML into the container
                $('#productDetailsContainer').html(productDetailsHtml);
            })
            .fail(function(xhr) {
                handleError(xhr, 'fetch single product');
            });
    } else {
        alert('Product ID not found in URL.');
    }
}

function editProductById(productId) {
    window.location.href = `edit/${productId}`
}

function deleteProductById(productId) {
    if (confirm('Are you sure you want to delete this product?')) {
        ajaxRequest('http://localhost:8080/api/v1/products/' + productId, 'DELETE')
            .done(function() {
                alert('Product deleted successfully!');
                window.location.href = 'index.html';
            })
            .fail(function(xhr) {
                handleError(xhr, 'delete');
            });
    }
}

// Run the appropriate function based on the page
$(document).ready(function() {
    // Check if the URL is for the home page or a specific product page.
    if (window.location.pathname === '/' || window.location.pathname.includes('index.html')) {
        fetchProducts();
    } else if (window.location.pathname.includes('/product/')) {
        // New logic to check for the product detail page
        fetchProductById();
    } else if (window.location.pathname.includes('/edit/')) {
        // New logic to check for the edit page
        fetchProductToEdit();
    }
});

function handleError(xhr, action) {
    var errorMsg = {
        404: 'Resource not found',
        403: 'Unauthorized request',
        500: 'Server error',
        0: 'Network error - request was blocked'
    };
    var status = xhr.status;
    var message = errorMsg[status] || 'Unexpected error: ' + status;
    alert('Failed to ' + action + ' product. ' + message);
}

/*
async function deleteProductById(productId) {
    const deletionConfirmation = confirm(`Are you sure you want to delete product with ${productId}?`)

    if (!deletionConfirmation) {
        return
    }

    try {
        const apiResponse = await fetch(`${PRODUCTS_API_URL}/${productId}`, {
            method: "DELETE"
        })
        if (!apiResponse.ok) {
            alert(`Error deleting product with ${productId} from API`)
        }
        alert(`Product with ${productId} deleted successfully`)
        window.location.href = "index.html"
    } catch (error) {
        alert("Error deleting product from API")
    }
}
*/
