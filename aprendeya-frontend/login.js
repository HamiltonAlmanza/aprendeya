const API = "http://localhost:8082/api/usuarios";

async function login() {
  const email = document.getElementById("email").value;
  const password = document.getElementById("password").value;

  const res = await fetch(`${API}/login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password })
  });

  if (res.ok) {
    const usuario = await res.json();
    localStorage.setItem("usuario", JSON.stringify(usuario));
    window.location.href = "usuarios.html";
  } else {
    document.getElementById("error").textContent = "Email o contraseña incorrectos";
  }
}