const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

async function addProduct(event) {
    // Prevent the default form submission (page reload)
    event.preventDefault();

    const formData = {
        title: document.getElementById("title").value,
        price: parseFloat(document.getElementById("price").value),
        description: document.getElementById("description").value,
        category: document.getElementById("productCategory").value,
        image: document.getElementById("imageURL").value,
        rating: {
            rate: parseFloat(document.getElementById('rating').value),
            count: parseInt(document.getElementById('ratingCount').value, 1)
        }
    };

    try {
        const response = await("http://localhost:8080/api/v1/products", {
            method: "POST",
            header: { "Content-Type": "application/json" },
            body: JSON.stringify(formData)
        });

        if (!response.ok) {
            throw new Error('HTTP error! status: ${response.status}}');
        }

        alert("Product added successfully!");
    } catch (error) {
        console.error("Error: ", error);
        alert("Failed to add product. Please try again later.");
    }

}
