import axios from "./axios";

export interface LoginCredentials {
  email: string; // antes username
  password: string;
}

export interface LoginResponse {
  token: string;
  user: {
    id: number;
    email: string;
    firstName: string;
    lastName: string;
    role: string;
  };
}

class AuthService {
  private readonly TOKEN_KEY = "authToken";
  private readonly USER_KEY = "userData";

  async login(credentials: LoginCredentials): Promise<LoginResponse> {
    try {
      // ✅ Llamada real al backend
      const response = await axios.post<LoginResponse>(
        "/api/auth/authenticate",
        credentials
      );

      // Guardar token y usuario
      this.setToken(response.data.token);
      this.setUser(response.data.user);

      return response.data;
    } catch (error) {
      console.error("Error en login:", error);
      throw error;
    }
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    localStorage.removeItem(this.USER_KEY);
  }

  isAuthenticated(): boolean {
    return !!localStorage.getItem(this.TOKEN_KEY);
  }

  getToken(): string | null {
    return localStorage.getItem(this.TOKEN_KEY);
  }

  setToken(token: string): void {
    localStorage.setItem(this.TOKEN_KEY, token);
  }

  getUser() {
    const user = localStorage.getItem(this.USER_KEY);
    return user ? JSON.parse(user) : null;
  }

  setUser(user: LoginResponse["user"]): void {
    localStorage.setItem(this.USER_KEY, JSON.stringify(user));
  }
}

export const authService = new AuthService();
