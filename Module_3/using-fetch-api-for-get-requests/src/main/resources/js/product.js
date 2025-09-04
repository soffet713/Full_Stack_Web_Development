const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

window.onload = function () {
    // fetch id parameter's value from window url
    const urlParams = new URLSearchParams(window.location.search)
    const productId = urlParams.get("id")

    fetchProductFromAPI(productId)
}

// Function to delete a product by ID
async function deleteProductById(id) {
    if(!confirm("Are you sure you want to delete this product?")) {
        return;
    }

    try {
        const response = await fetch('http://localhost:8080/api/v1/products/${id}', {
            method: 'DELETE'
        });
        if (!response.ok) {
            throw new Error('Failed to delete the product.');
        }
        alert('Product deleted successfully!');
        // Redirect to main page after deletion
        window.location.href = 'index.html';
    } catch (error) {
        console.error("Error deleting product: ", error);
        displayError("Failed to delete the product.")
    }
}