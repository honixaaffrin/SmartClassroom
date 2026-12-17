const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", function(event) {

        event.preventDefault();

        const email =
            document.getElementById("email").value;

        const password =
            document.getElementById("password").value;

        const message =
            document.getElementById("loginMessage");


        if (
            email === "teacher@gmail.com" &&
            password === "demo123"
        ) {

            window.location.href = "dashboard.html";

        } else {

            message.textContent =
                "Invalid email or password";

            message.style.color = "red";
        }

    });

}