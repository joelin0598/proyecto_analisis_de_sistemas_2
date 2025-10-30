🧾 README.md — Mantenimiento Urbano

# 🏙️ Mantenimiento Urbano — Sistema Modular Fullstack

Sistema completo para la gestión de mantenimiento urbano, desarrollado con arquitectura hexagonal, integración continua, monitoreo en tiempo real y despliegue automatizado.
Este proyecto fue diseñado para defensa académica, pero está listo para producción real.

---

## 🚀 Tecnologías

- **Frontend:** React + TypeScript + Tailwind + Vite
- **Backend:** Spring Boot + Java 17 + PostgreSQL
- **Infraestructura:** Docker + Render
- **CI/CD:** GitHub Actions + Docker Build + Auto Deploy

---

## 🧱 Arquitectura

- **Hexagonal (Ports & Adapters):** Separación clara entre lógica, infraestructura y controladores
- **Modularidad:** Cada dominio (Solicitudes, Finanzas, Eventos) vive en su propio paquete
- **SPA:** Navegación fluida con React Router, servido desde Spring Boot

---

## 📦 Estructura del Proyecto

proyecto_analisis_de_sistemas_2/
├── frontend/ # React + Vite + Tailwind
│ └── dist/ # Build copiado al backend
├── MantenimientoUrbano-Backend/ │
├── src/main/java/ # Código fuente modular │
├── src/main/resources/static/ # Archivos frontend servidos │
├── Dockerfile # Imagen Docker del backend
│ └── pom.xml # Configuración Maven
└── .github/workflows/ci.yml # Pipeline CI/CD

Código

---

## ⚙️ CI/CD

- **CI:** Cada push a `main` compila el frontend, lo integra al backend, ejecuta pruebas y construye el `.jar`
- **CD:** Render despliega automáticamente desde GitHub usando Docker
- **Validación:** Pruebas unitarias en `application.test`, build reproducible, logs en tiempo real

---

## 🧪 Cómo correr localmente

```bash
# 1. Compilar frontend
cd frontend
npm install
npm run build
```

# 2. Copiar al backend

cp -r dist/\* ../MantenimientoUrbano-Backend/src/main/resources/static/

# 3. Compilar backend

cd ../MantenimientoUrbano-Backend
mvn clean package

# 4. Ejecutar

java -jar target/MantenimientoUrbano-Backend-0.0.1-SNAPSHOT.jar
🐳 Docker
bash

# Build de imagen

docker build -t mantenimiento-urbano-backend .

# Ejecutar contenedor

docker run -p 8080:8080 mantenimiento-urbano-backend

📚 Documentación
Diagramas C4 y UML

README técnico para defensa académica

Scripts reproducibles para despliegue y troubleshooting

🧠 Autor
Joel Morales — Fullstack Developer, arquitecto distribuido, documentador profesional y líder técnico académico.

“Este sistema no solo funciona. Está documentado, monitoreado, dockerizado y listo para producción. Si querés alguien que entregue con calidad, claridad y actitud, aquí estoy.”

🧨 Demo
🔗 https://mantenimiento-urbano.onrender.com

📬 Contacto
GitHub: joelin0598

Email: joelmorales0598@gmail.com
