const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

// fetch id parameter's value from window url
const urlParams = new URLSearchParams(window.location.search)
const productId = urlParams.get("id")

function updateProduct(productId, updatedData) {
    ajaxRequest('http://localhost:8080/api/v1/products/' + productId, 'PUT', updatedData)
        .done(function() {
            alert('Product updated successfully!');
            window.location.href = 'index.html';
        })
        .fail(function(xhr) {
            handleError(xhr, 'update');
        });
}

function loadProductForEditing(productId) {
    ajaxRequest('http://localhost:8080/api/v1/products/' + productId, 'GET')
        .done(function(product) {
            $('#title').val(product.title);
            $('#price').val(product.price);
            $('#description').val(product.description);
            $('#productCategory').val(product.category);
            $('#imageURL').val(product.image);
            $('#rating').val(product.rating.rate);
            $('#ratingCount').val(product.rating.count);

            $('#productForm').off('submit').on('submit', function(event) {
                event.preventDefault();
                var updatedProduct = {
                    title: $('#title').val(),
                    price: parseFloat($('#price').val()),
                    description: $('#description').val(),
                    category: $('#productCategory').val(),
                    image: $('#imageURL').val(),
                    rating: {
                        rate: parseFloat($('#rating').val()),
                        count: parseInt($('#ratingCount').val(), 10)
                    }
                };
                updateProduct(productId, updatedProduct);
            });
        })
        .fail(function(xhr) {
            handleError(xhr, 'fetch');
        });
}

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
window.onload = function () {
    fetchProductFromAPI(productId)

    document.getElementById("editProductForm").addEventListener("submit", function (event) {
        event.preventDefault()
        updateProduct(productId)
    })
}

async function fetchProductFromAPI(productId) {
    try {
        const apiResponse = await fetch(`${PRODUCTS_API_URL}/${productId}`)
        if (!apiResponse.ok) {
            alert(`Error fetching product with ${productId} from API`)
        }
        await apiResponse.json().then(product => {
            preFillFormData(product)
        })
    } catch (error) {
        alert("Error fetching product from API")
    }
}

function preFillFormData(product) {
    document.getElementById("title").value = product.title
    document.getElementById("price").value = product.price
    document.getElementById("description").value = product.description
    document.getElementById("productCategory").value = product.category
    document.getElementById("imageURL").value = product.image
    document.getElementById("rating").value = product.rating.rate
    document.getElementById("ratingCount").value = product.rating.count
}

async function updateProduct(productId) {
    const updatedProduct = {
        title: document.getElementById("title").value,
        price: parseFloat(document.getElementById("price").value),
        description: document.getElementById("description").value,
        category: document.getElementById("productCategory").value,
        image: document.getElementById("imageURL").value,
        rating: {
            rate: parseFloat(document.getElementById("rating").value),
            count: parseInt(document.getElementById("ratingCount").value)
        }
    }

    try {
        await fetch(`${PRODUCTS_API_URL}/${productId}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedProduct)
        })
        alert(`Product with ${productId} updated successfully`)
        loadProductDetailsPage(productId)
    } catch (error) {
        alert("Error updating product in API")
    }
}

function loadProductDetailsPage() {
    window.location.href = `product.html?id=${productId}`
}
*/