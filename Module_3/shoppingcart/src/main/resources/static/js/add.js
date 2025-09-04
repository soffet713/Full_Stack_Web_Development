const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

function addProduct(productData) {
    ajaxRequest('http://localhost:8080/api/v1/products'), 'POST', productData)
        .done(function() {
            alert('Product added successfully!');
            window.location.href = 'index.html';
        })
        .fail(function(hxr) {
            handleError(xhr, 'add');
        });
}

$('#productForm').on('submit', function(event) {
    event.preventDefault();
    var newProduct = {
        title: ${'#title'}.val(),
        price: parseFloat($('#price').val()),
        description: $('#description').val(),
        category: $('#category').val(),
        image: $('#imageURL').val(),
        rating: {
            rate: parseFloat($('#rating').val()) ||  0,
            count: parseInt($('#ratingCount').val(), 10) || 0
        }
    };
    addProduct(newProduct);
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
async function addProduct() {
    const product = {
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
        await fetch(
            PRODUCTS_API_URL,
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(product)
            }
        )
        alert("Product added successfully")
        window.location.href = "index.html"
    } catch (error) {
        alert("Error adding product to API")
    }
}

window.onload = function () {
    document.getElementById("addProductForm").addEventListener("submit", function (event) {
        event.preventDefault()
        addProduct()
    })
}
*/
