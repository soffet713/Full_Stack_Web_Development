const PRODUCTS_API_URL = "http://localhost:8080/api/v1/products"

let products = []

async function fetchAllProducts() {
    try {
        const apiResponse = await fetch(PRODUCTS_API_URL)
        products = await apiResponse.json()
        displayProducts(products)
    } catch (error) {
        console.error("Error fetching products: ", error)
    }
}

function displayProducts() {
    const productsContainer = document.getElementById("productContainer")
        productsContainer.innerHTML = ""

    products.forEach(product => {
        const productElement = document.createElement("div")
        productElement.classList.add("product-card")
        product.Element.innerHTML = `
        <img src="${product.image}" alt="${product.title}">
        <a href="product.html?id=${product.id}">${product.title}</a>
        <p>$${product.price.toFixed(2)} Rating: ${product.rating.rate}</p>
        `
        productsContainer.appendChild(productElement)
    })
}

window.onload = () => {
    fetchAllProducts()
};