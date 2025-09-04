function initPage() {
    console.log("Page loaded!");
}

function showProductImage() {
    const productImageSection = document.getElementById("productImageSection");

    const productName = document.getElementById("productImage");
    
    const productCategory = document.getElementById("productCategory").value;

    if (productCategory === "") {
        productName.src = '';
        productImageSection.style.display = "none";
    } else {
        let imageName = "";

        if (productCategory === 'watch') {
            imageName = 'smartwatch.png';
        } else {
            imageName = productCategory.toLowerCase() + '.png';
        }

        imageName = 'images/' + imageName;

        productName.src = imageName;
        productImageSection.style.display = "block";
    }

    
}

function submitForm() {
    let isValid = true;

    clearErrors();

    if (isValid) {
        document.getElementById("productForm").style.display = "none";
        document.getElementById("thanksMessage").style.display = "block";
    }
}

function clearErrors() {
    const errors = document.querySelectorAll(".error-message");
    errors.forEach(error => error.innerHTML = "");
}

function displayError(elementId, message) {
    document.getElementById(elementId).innerHTML = message;
}
