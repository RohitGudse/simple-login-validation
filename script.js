function login() {
    let user = document.getElementById("u").value;
    let pass = document.getElementById("p").value;
    let msg = document.getElementById("msg");

    if (user === "admin" && pass === "1234") {
        msg.style.color = "green";
        msg.innerText = "Login Successful";
    } else {
        msg.style.color = "red";
        msg.innerText = "Invalid Credentials";
    }
}
