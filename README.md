# KAPA 3D – Codificación de módulos
**Evidencia:** GA7-220501096-AA2-EV01  
**Aprendiz:** Laura Giselle Hernandez Rojas  
**Programa:** Tecnólogo en Análisis y Desarrollo de Software – SENA

## Descripción
Módulo Java de consola para gestionar productos de KAPA 3D. Utiliza JDBC para conectarse a MySQL e implementa insertar, consultar, actualizar y eliminar. El script crea las nueve tablas del modelo relacional anterior: cliente, producto, material, inventario, cotizacion, detalle_cotizacion, pedido, detalle_pedido y producto_material.

## Requisitos
- JDK 17
- MySQL Server 8+
- Maven
- Visual Studio Code (se recomienda Extension Pack for Java)

## Base de datos
Ejecuta `database/kapa3d.sql` desde MySQL Workbench. Crea la base de datos `kapa3d` y las nueve tablas.

## Conexión
Por defecto: `jdbc:mysql://localhost:3306/kapa3d`, usuario `root`, contraseña vacía. Si tu MySQL tiene contraseña, configura en PowerShell:
```powershell
$env:KAPA_DB_USER="root"
$env:KAPA_DB_PASSWORD="TU_CLAVE"
```
También puedes definir `KAPA_DB_URL` si tu servidor usa otro puerto.

## Ejecutar
Desde la terminal de VS Code, en la carpeta que contiene `pom.xml`:
```bash
mvn clean compile
mvn exec:java
```

## CRUD implementado
- Crear: registra productos.
- Leer: lista todos los productos y el DAO permite consultar por ID.
- Actualizar: modifica un producto existente.
- Eliminar: elimina por ID; MySQL impedirá eliminar productos relacionados con detalles de cotizaciones o pedidos, según las restricciones de integridad.

## Paquetes
- `model`: entidad Producto.
- `dao`: operaciones SQL con PreparedStatement.
- `database`: conexión JDBC.
- `app`: menú y punto de entrada.

## Git
```bash
git init
git add .
git commit -m "Codificación inicial del módulo KAPA 3D"
```
Crea un repositorio remoto en GitHub y enlázalo:
```bash
git remote add origin URL_DEL_REPOSITORIO
git branch -M main
git push -u origin main
```

## Alcance
El CRUD funcional de esta versión se concentra en la entidad Producto. Las otras ocho tablas quedan creadas de acuerdo con el modelo relacional para la ampliación de clientes, materiales, inventario, cotizaciones y pedidos.
