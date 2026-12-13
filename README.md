<div align="center">

# TecnoByte

**Aplicación Android para la gestión de una tienda de informática**

![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-SDK%2024%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?style=for-the-badge&logo=gradle&logoColor=white)

</div>

---

## Índice

- [Descripción](#descripción)
- [Tipos de usuario](#tipos-de-usuario)
- [Modelo de datos](#modelo-de-datos)
- [Contenido de esta entrega](#contenido-de-esta-entrega)
- [Tecnologías](#tecnologías)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Ejecución](#ejecución)

---

## Descripción

**TecnoByte** es una aplicación móvil para una tienda de informática dedicada a la venta de ordenadores, portátiles, componentes y periféricos, que además ofrece un **servicio técnico de reparación**.

El objetivo es centralizar la gestión de la tienda en una única aplicación:

- Los **clientes** consultan el catálogo, realizan pedidos y siguen el estado de sus reparaciones sin necesidad de contactar con la tienda.
- Los **empleados** controlan el stock, preparan los pedidos y actualizan el estado de las reparaciones.
- El **administrador** gestiona los productos y los usuarios de la aplicación.

---

## Tipos de usuario

| Rol | Permisos |
|:---|:---|
| **Cliente** | Consultar el catálogo, gestionar el carrito, realizar pedidos y consultar el estado de sus pedidos y reparaciones. |
| **Empleado** | Modificar el stock, preparar y enviar pedidos y registrar reparaciones (equipo, avería y estado). |
| **Administrador** | Gestionar productos, consultar todos los pedidos y administrar usuarios (cambiar rol, dar de baja, eliminar). |

---

## Modelo de datos

| Entidad | Atributos |
|:---|:---|
| **Usuario** | nombre, email, contraseña, rol, activo |
| **Producto** | id, nombre, categoría, marca, precio, stock, descripción, foto |
| **Pedido** | id, cliente, fecha, productos, total, estado |
| **Reparación** | id, cliente, equipo, avería, precio, estado |

---

## Contenido de esta entrega

### Logo

Una **T formada por 8 cuadrados**, que representan los **8 bits de un byte**. El último bit aparece en amarillo, como si estuviera encendido.

### Login · `Login.kt`

- Campos de email y contraseña con icono.
- Botón para mostrar u ocultar la contraseña.
- Botón **CANCELAR**, que borra los datos introducidos.
- Botón **ENTRAR**, activo solo cuando ambos campos están rellenos.

### Registro · `Register.kt`

- Campos de nombre, email y contraseña con icono.
- Botón para mostrar u ocultar la contraseña.
- Botón **CANCELAR**, que borra los datos introducidos.
- Botón **REGISTRARSE**, activo solo cuando todos los campos están rellenos.

Cada pantalla está implementada como una **Activity** independiente.

---

## Tecnologías

| Tecnología | Uso |
|:---|:---|
| **Kotlin** | Lenguaje de programación |
| **Jetpack Compose** | Interfaz de usuario |
| **Material 3** | Componentes y tema visual |
| **Material Icons Extended** | Iconos de los formularios |
| **Gradle (Kotlin DSL)** | Gestión del proyecto y dependencias |
| **Android Studio** | Entorno de desarrollo |

**Requisitos:** Android 7.0 (SDK 24) o superior · compilado con SDK 37.

---

## Estructura del proyecto

```
app/src/main/
├── java/org/ies/tecnobyte/
│   ├── Login.kt          → pantalla de inicio de sesión
│   ├── Register.kt       → pantalla de registro
│   └── ui/theme/         → colores, tema y tipografía
├── res/drawable/
│   └── tblogo            → logo de la aplicación
└── AndroidManifest.xml   → declaración de las Activities
docs/
├── logo.png
└── Propuesta_TecnoByte.pdf
```

---

## Ejecución

```bash
git clone https://github.com/ag-hp/TecnoByte.git
```

1. Abrir el proyecto con **Android Studio**.
2. Esperar a que finalice el *Gradle Sync*.
3. Ejecutar con **Run ▶** en un emulador o dispositivo físico.
