# 🚀 Platform Orders NTT - Docker Setup

### 📦 Construir la imagen
```bash
docker build -t platform-orders-ntt .
```

### ▶️ Ejecutar la aplicación
```bash
docker compose up -d
```

### 🧠 Acceso
- App: [http://localhost:8080](http://localhost:8080)
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
  - JDBC URL: `jdbc:h2:file:/data/ordersdb`
  - Usuario: `sa`
  - Password: *(vacío)*

### 🧹 Detener y eliminar contenedores
```bash
docker compose down -v
```
