import axios from "axios";

// ✅ Cliente Axios configurado con JWT y manejo de errores global
const apiClient = axios.create({
  baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080",
  timeout: 30000,
  headers: {
    "Content-Type": "application/json",
  },
});

// 🔐 Interceptor para incluir el token JWT en cada request
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("authToken");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// 🚨 Interceptor global de errores (manejo de expiración de token)
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem("authToken");
      localStorage.removeItem("userData");
      localStorage.removeItem("refreshToken");

      // Evita redirecciones infinitas
      if (!["/login", "/"].includes(window.location.pathname)) {
        window.location.href = "/login";
      }
    }

    console.error("Error en la petición:", error);
    return Promise.reject(error);
  }
);

export default apiClient;
