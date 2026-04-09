# SIG Variedades — Sistema Integral de Gestión
**Proyecto SENA | Tecnología en Análisis y Desarrollo de Software**  
Componente Formativo CF30 — Construcción de aplicaciones con JAVA

---

## 📁 Estructura del Proyecto

```
SIG_Variedades/
├── src/
│   └── com/
│       └── sigvariedades/
│           ├── conexion/
│           │   └── ConexionDB.java        ← Singleton JDBC
│           ├── modelo/
│           │   ├── Cliente.java
│           │   ├── Proveedor.java
│           │   ├── Producto.java
│           │   └── Inventario.java
│           ├── dao/
│           │   ├── ClienteDAO.java        ← CRUD Clientes
│           │   ├── ProveedorDAO.java      ← CRUD Proveedores
│           │   ├── ProductoDAO.java       ← CRUD Productos
│           │   └── InventarioDAO.java     ← Gestión Stock
│           └── vista/
│               └── VentanaPrincipal.java  ← GUI Swing
├── sql/
│   └── sig_variedades.sql                 ← Script BD MySQL
├── lib/
│   └── mysql-connector-j-8.x.x.jar       ← Driver JDBC (agregar)
└── README.md
```

---

## ⚙️ Requisitos

- Java JDK 11 o superior
- MySQL Server 8.0+
- MySQL Connector/J (driver JDBC) — descargar en: https://dev.mysql.com/downloads/connector/j/
- IDE: NetBeans, IntelliJ IDEA o Eclipse

---

## 🚀 Configuración Inicial

### 1. Crear la base de datos
```sql
-- Ejecutar en MySQL Workbench o consola MySQL:
SOURCE /ruta/al/proyecto/sql/sig_variedades.sql;
```

### 2. Configurar credenciales
Editar el archivo `src/com/sigvariedades/conexion/ConexionDB.java`:
```java
private static final String USUARIO  = "root";       // tu usuario MySQL
private static final String PASSWORD = "tu_password"; // tu contraseña MySQL
```

### 3. Agregar el driver JDBC
Descargar `mysql-connector-j-8.x.x.jar` y copiarlo a la carpeta `lib/`.  
En el IDE, agregar el JAR al classpath del proyecto.

### 4. Ejecutar
Correr la clase `VentanaPrincipal.java` (contiene el método `main`).

---

## 🗂️ Módulos del Sistema

| Módulo       | Funcionalidades                              |
|--------------|----------------------------------------------|
| Clientes     | Insertar, Consultar, Actualizar, Eliminar    |
| Proveedores  | Insertar, Consultar, Actualizar, Eliminar    |
| Productos    | Insertar, Consultar, Actualizar, Eliminar    |
| Inventario   | Actualizar stock, Ver bajo stock, Refrescar  |

---

## 📐 Estándares de Codificación Aplicados

| Elemento     | Convención                        | Ejemplo                    |
|--------------|-----------------------------------|----------------------------|
| Clases       | PascalCase                        | `ClienteDAO`, `ConexionDB` |
| Métodos      | camelCase + verbo                 | `insertarCliente()`        |
| Variables    | camelCase                         | `idCliente`, `listaClientes` |
| Paquetes     | minúsculas con dominio invertido  | `com.sigvariedades.dao`    |
| Constantes   | UPPER_SNAKE_CASE                  | `COLOR_PRIMARIO`           |

---

## 🔗 Subir a GitHub (Versionamiento)

```bash
# 1. Inicializar repositorio local
cd SIG_Variedades
git init

# 2. Agregar todos los archivos
git add .

# 3. Primer commit
git commit -m "feat: estructura inicial SIG Variedades con JDBC MySQL"

# 4. Conectar con repositorio remoto (crear primero en github.com)
git remote add origin https://github.com/tu-usuario/sig-variedades.git

# 5. Subir
git push -u origin main
```

### Flujo de commits recomendado:
```bash
git add .
git commit -m "feat: agregar módulo de ventas"
git push
```

---

## 🏗️ Arquitectura (Patrón DAO)

```
Vista (Swing)
    ↓
DAO (acceso a datos con JDBC)
    ↓
ConexionDB (Singleton)
    ↓
MySQL (sig_variedades)
```

---

## 👥 Autor
Proyecto desarrollado como parte del programa de formación SENA  
Tecnología en Análisis y Desarrollo de Software — Ficha 3118494
