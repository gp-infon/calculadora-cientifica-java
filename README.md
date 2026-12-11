# 🧮 Calculadora Científica y Graficadora 2D

Aplicación de escritorio en Java y MySQL diseñada para evaluar expresiones algebraicas, graficar funciones en el plano cartesiano y gestionar historiales independientes por perfil de usuario.

## 📸 Vista previa y arquitectura

### 1. Calculadora científica y evaluador algebraico
Interfaz capaz de resolver operaciones matemáticas avanzadas y expresiones con variables de forma inmediata, con acceso directo (`.exe`) desde el escritorio.

<img width="1073" height="767" alt="Captura de pantalla 2026-12-10 172904" src="https://github.com/user-attachments/assets/5f6daba8-3de8-4a68-b3bf-ca3bec405447" />


### 2. Graficador cartesiano 2D
Módulo visual integrado para representar funciones matemáticas en el plano cartesiano con rastreo dinámico de coordenadas.

<img width="652" height="556" alt="Captura de pantalla 2026-12-10 210214" src="https://github.com/user-attachments/assets/977ec01e-ce47-423d-9703-66482268c161" />


### 3. Selector de perfiles y administración de usuarios (CRUD)
Cambio rápido entre usuarios mediante un menú desplegable (`JComboBox`) sin bloqueos innecesarios, respaldado por un módulo dedicado para crear, consultar, modificar y eliminar perfiles en la base de datos.

<img width="666" height="569" alt="Captura de pantalla 2026-12-10 210004" src="https://github.com/user-attachments/assets/b9d2cdab-0910-48e8-a15d-177c183334f3" />
<img width="1366" height="768" alt="Jcombox usuarios" src="https://github.com/user-attachments/assets/e512ff3e-de30-4e75-a3c6-b3df682a2cec" />


### 4. Historial persistente y arquitectura en MySQL
Registro automático de operaciones vinculadas a cada perfil mediante llaves foráneas en MySQL, desarrollado con separación por capas (Modelos/POJOs, clases Admin/DAO, Vistas y Conexión JDBC).

<img width="658" height="555" alt="Captura de pantalla 2026-12-10 210134" src="https://github.com/user-attachments/assets/38013f6f-095f-423c-b588-eb1013c6e9aa" />
<img width="880" height="545" alt="Captura de pantalla 2026-12-10 164919" src="https://github.com/user-attachments/assets/266a941b-e540-4bdc-a190-fc60693b5d6e" />


## 🛠️ Tecnologías utilizadas
- **Lenguaje e interfaz:** Java (Swing, Graphics2D), NetBeans IDE
- **Base de datos:** MySQL, MySQL Workbench, JDBC
- **Distribución:** Ejecutable de escritorio (`.exe`) disponible en la sección **Releases**

## 🚀 Cómo ejecutar el proyecto
1. **Importar base de datos:** Abre MySQL Workbench y ejecuta el archivo `.sql` incluido en la carpeta del proyecto para crear las tablas de usuarios e historial.
2. **Configurar conexión:** Abre el proyecto en NetBeans, entra a la clase de conexión (`Conexion.java`) y coloca el usuario y contraseña de tu servidor MySQL local.
3. **Ejecutar:** Verifica que el conector de MySQL (`.jar`) esté cargado en *Libraries* y ejecuta la ventana principal de la calculadora, o descarga el ejecutable directamente desde la pestaña **Releases**.
