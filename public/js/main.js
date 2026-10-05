
document.addEventListener("DOMContentLoaded", function(){
    fetch("includes/header.html")
    .then(response => response.text())
    .then(data =>{
        document.getElementById("header-container").innerHTML = data;
    })
    .catch(error => console.log("Lỗi tải header", error));

    fetch("includes/footer.html")
    .then(response => response.text())
    .then(data =>{
        document.getElementById("footer-container").innerHTML= data;
    })
    .catch(error => console.log("Lỗi tải footer", error));
});

// Tải Header
fetch("../public/includes/header.html")
    .then(response => response.text())
    .then(data => {
        document.getElementById("header").innerHTML = data;
    });

// Tải Footer
fetch("../public/includes/footer.html")
    .then(response => response.text())
    .then(data => {
        document.getElementById("footer").innerHTML = data;
    });

