async function editProduct(event) {
    // Prevent the default form submission (page reload)
    event.preventDefault();

}

function populateForm(product) {
    const elements = {
        title: document.getElementById("title"),
        price: document.getElementById("price"),
        description: document.getElementById("description"),
        category: document.getElementById("productCategory"),
        imageURL: document.getElementById("imageURL"),
        rating: document.getElementById('rating'),
        count: document.getElementById('ratingCount')
    };

    elements.title.value = product.title;
    elements.price.value = product.price;
    elements.description.value = product.description;
    elements.productCategory.value = product.category;
    elements.imageURL.value = product.image;
    elements.rating.value = product.rating?.rate ?? "";
    elements.ratingCount.value = product.rating?.count ?? "";
}

async function updateProduct(updatedProduct) {
    try {
        const response = await fetch('http:/localhost:8080/api/v1/products/${productId}', {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(updatedProduct)
        });

        if(!response.ok) {
            throw new Error('HTTP error! status: ${response.status}');
        }

        alert("Product updated successfully!");
        window.location.href = "index.html";
    } catch (error) {
        console.error("Error updating product: ", error);
        alert("Failed to update product. Please try again.")
    }
}