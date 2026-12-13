<h1 align="center">TecnoByte</h1>

<p align="center">App Android para gestionar una tienda de informática</p>

---

Proyecto de la asignatura **Programación Multimedia y Dispositivos Móviles** (2º DAM).
Es el proyecto que vamos a ir haciendo **durante todo el curso**: en cada entrega se añaden pantallas nuevas según lo que vemos en clase.

## 💡 La propuesta

TecnoByte es una app para una **tienda de informática de barrio**, de las que venden ordenadores, portátiles, componentes y periféricos y que además **reparan equipos**.

La idea es tener todo en el móvil:

- Los **clientes** ven el catálogo, hacen pedidos y miran cómo va la reparación de su ordenador sin tener que llamar a la tienda.
- Los **empleados** controlan el stock, preparan los pedidos y van cambiando el estado de las reparaciones.
- El **administrador** gestiona los productos y los **usuarios** de la app.

Como recomendó el profesor, es una app de **gestión con usuarios**: cada persona entra con su cuenta y según su **rol** puede hacer unas cosas u otras. El administrador puede cambiar el rol de los demás, darlos de baja o borrarlos.

## 👥 Tipos de usuario

| Rol | Qué puede hacer |
|---|---|
| **Cliente** | Ver el catálogo, añadir productos al carrito, hacer pedidos y ver el estado de sus pedidos y reparaciones. |
| **Empleado** | Cambiar el stock, preparar y enviar pedidos y registrar reparaciones (equipo, avería y estado). |
| **Administrador** | Añadir, editar y borrar productos, ver todos los pedidos y gestionar los usuarios (cambiar rol, dar de baja, eliminar). |

## 📱 Pantallas

| Pantalla | Qué hace | Quién la ve | Estado |
|---|---|---|---|
| Login | Entrar con email y contraseña | Todos | ✅ Hecha |
| Registro | Crear una cuenta eligiendo el tipo de usuario | Todos | ✅ Hecha |
| Inicio | Saludo, ofertas y últimos productos | Todos | ⏳ Pendiente |
| Catálogo | Lista de productos por categoría con foto, precio y stock | Todos | ⏳ Pendiente |
| Detalle de producto | Características y botón de añadir al carrito | Todos | ⏳ Pendiente |
| Carrito | Productos elegidos, total y hacer pedido | Cliente | ⏳ Pendiente |
| Mis pedidos | Pedidos y su estado (pendiente / enviado / entregado) | Cliente | ⏳ Pendiente |
| Reparaciones | Equipos en la tienda y su estado (recibido / en reparación / listo) | Cliente y empleado | ⏳ Pendiente |
| Productos y stock | Añadir, editar y borrar productos y cambiar unidades | Empleado y admin | ⏳ Pendiente |
| Gestión de usuarios | Lista de usuarios para cambiar rol, dar de baja o borrar | Admin | ⏳ Pendiente |
| Perfil | Ver y cambiar mis datos y cerrar sesión | Todos | ⏳ Pendiente |

## 🗂️ Datos que maneja la app

- **Usuario:** nombre, email, contraseña, rol, activo
- **Producto:** id, nombre, categoría, marca, precio, stock, descripción, foto
- **Pedido:** id, cliente, fecha, productos, total, estado
- **Reparación:** id, cliente, equipo, avería, precio, estado

## 🛣️ Cómo vamos a seguir trabajando en ella

Sí, la app está pensada para **ir creciendo todo el curso**. Cada fase usa lo que vamos aprendiendo en clase:

| Fase | Qué se añade | Lo que usamos |
|---|---|---|
| **1. Ahora** ✅ | Logo, Login y Registro | Componentes y estados (`remember`, `mutableStateOf`), `TextField`, `Button`, `Checkbox`, `RadioButton` |
| **2** | Pantalla de inicio y catálogo con una lista de productos de prueba | Listas con `LazyColumn`, `Card`, imágenes |
| **3** | Moverse entre pantallas y menú según el rol | Navegación |
| **4** | Carrito, pedidos y reparaciones | Más estados y formularios, separar la lógica con `ViewModel` |
| **5** | Guardar usuarios, productos y pedidos de verdad | Base de datos (Room o Firebase) |
| **6** | Gestión de usuarios para el admin y retoques finales | Todo lo anterior |

El orden puede cambiar según cómo vayamos avanzando en la asignatura.

## ✅ Lo que hay en esta entrega

- **Logo:** una **T hecha con 8 cuadrados**, que son los **8 bits de un byte**. El último bit está en amarillo y brilla, como si se encendiera. Se usa en las pantallas y como icono de la app.
- **Login** (`Login.kt`): email y contraseña, un `Checkbox` para ver la contraseña y mensajes si falta algo o los datos están mal. Desde aquí se va al registro.
- **Registro** (`Registro.kt`): nombre, email, contraseña y repetir contraseña, y el tipo de usuario con `RadioButton`. Comprueba que:
  - no haya campos vacíos
  - el email tenga `@`
  - la contraseña tenga al menos 6 caracteres
  - las dos contraseñas sean iguales
- Cada pantalla es una **Activity** distinta, como en los ejercicios de clase.

> ⚠️ De momento **los usuarios no se guardan**: el registro solo comprueba los datos y enseña un mensaje. Se guardarán cuando veamos bases de datos (fase 5).

### Usuario de prueba

| Email | Contraseña | Rol |
|---|---|---|
| `admin@tecnobyte.com` | `admin123` | Administrador |

## 🛠️ Tecnologías

- **Kotlin**
- **Jetpack Compose** con Material 3
- Android Studio y Gradle (Kotlin DSL)
- SDK 37 (mínimo SDK 24)

## 📁 Estructura

```
app/src/main/
├── java/org/ies/tecnobyte/
│   ├── Login.kt          → pantalla de login
│   ├── Registro.kt       → pantalla de registro
│   └── ui/theme/         → colores, tema y letra
├── res/drawable/
│   └── ic_logo.xml       → el logo
└── AndroidManifest.xml   → las dos Activities (Login es la que se abre al empezar)
docs/
├── logo.png / logo.svg
└── Propuesta_TecnoByte.pdf
```

## ▶️ Cómo ejecutarla

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/ag-hp/TecnoByte.git
   ```
2. Abrir la carpeta con **Android Studio**.
3. Esperar a que termine el *Gradle Sync*.
4. Darle a **Run ▶️** con un emulador o un móvil conectado.
