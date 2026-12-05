# 📱 PokéDex Android - Práctica de Interfaces Móviles

![Android](https://img.shields.io/badge/Platform-Android-green.svg)
![Material Design 3](https://img.shields.io/badge/Design-Material%203%20%2F%20You-blue.svg)
![Status](https://img.shields.io/badge/Status-Completado-brightgreen.svg)

## 👤 Información del Estudiante
- **Nombre completo:** Martinez Millan Alexander
- **Matrícula / No. Control:** 236020045
- **Materia:** Diseño y Desarrollo de Interfaces Móviles
- **Docente:** Gustavo Moises Romero Gonzalez
- **Fecha de entrega:** 05/12/2026

---

## 📖 1. Descripción del Proyecto
Aplicación móvil nativa para Android desarrollada en **Android Studio** utilizando **Kotlin** y los lineamientos de diseño **Material 3** y **Material You**. La aplicación funciona como una **PokéDex interactiva** que consume datos en tiempo real desde la API pública **PokéAPI**, permitiendo explorar el catálogo de criaturas, filtrar por nombre o tipo elemental, visualizar estadísticas detalladas y almacenar información localmente para optimizar el rendimiento y la disponibilidad sin conexión.

---

## 🧠 2. Investigación y Arquitectura
### Arquitectura de Software
El proyecto implementa el patrón arquitectónico **MVVM (Model-View-ViewModel)** combinado con el principio de **Única Fuente de Verdad (Single Source of Truth)** mediante un Repositorio y programación asíncrona con **Kotlin Coroutines** y **StateFlow** para mantener una interfaz reactiva y desacoplada del ciclo de vida.

- **Capa de Datos:** Consumo de servicios REST mediante **Retrofit** (cliente HTTP) y persistencia local / almacenamiento en caché mediante **Room / DataStore** para minimizar peticiones repetitivas a la red.
- **Capa de Dominio / Lógica:** Gestión de estados de interfaz (`Loading`, `Success`, `Error`) y lógica de filtrado dinámico en memoria a través del `ViewModel`, coordinado con el `PokéDex Repository`.
- **Capa de Presentación (UI):** Vistas construidas con componentes modernos de **Material Design 3** con soporte adaptativo para temas dinámicos (**Material You**), modo claro y modo oscuro.

### Diagrama de Arquitectura / Flujo de Navegación

![Diagrama de Arquitectura MVVM](docs/arquitectura.png)

---

## 🎨 3. Proceso de Diseño (UX/UI)

### 3.1. Bocetos (Sketches)
Trazos iniciales de baja fidelidad enfocados en definir la distribución espacial de los elementos clave: barra superior de búsqueda, selector desplegable de tipos, cuadrícula/lista de tarjetas de Pokémon y jerarquía de información en la vista de detalle.

| Pantalla Principal (Lista) | Pantalla de Detalle |
| :---: | :---: |
| ![Sketch Home](docs/sketch_home.png) | ![Sketch Detalle](docs/sketch_detail.png) |

### 3.2. Esquemas Estructurales (Wireframes)
Esquemas en escala de grises desarrollados para validar la jerarquía visual, proporciones de contenedores, áreas táctiles y flujo de navegación del usuario antes de aplicar estilos visuales.

| Wireframe Lista | Wireframe Filtros / Búsqueda | Wireframe Detalle |
| :---: | :---: | :---: |
| ![Wireframe 1](docs/wireframe_1.png) | ![Wireframe 2](docs/wireframe_2.png) | ![Wireframe 3](docs/wireframe_3.png) |

### 3.3. Maquetado Visual (Mockups)
Propuesta visual de alta fidelidad aplicando el sistema de elevación, formas redondeadas, tipografía y tokens de color dinámicos de Material 3, adaptando los acentos visuales según el tipo elemental de cada Pokémon.

| Mockup Pantalla Principal | Mockup Pantalla de Detalle |
| :---: | :---: |
| ![Mockup Home](docs/mockup_home.png) | ![Mockup Detalle](docs/mockup_detail.png) |

---

## 🚀 4. Propuestas de Mejora Implementadas

A partir del análisis del proyecto base, se implementaron las siguientes **3 mejoras**:

### Mejora 1: Rediseño de Interfaz y Experiencia de Usuario (Material 3)
- **Problema detectado:** La interfaz original carecía de jerarquía visual clara, retroalimentación durante la carga de imágenes y adaptación estética moderna.
- **Solución implementada:** Se migraron los contenedores a tarjetas elevadas de Material 3 (`ElevatedCard` / `MaterialCardView`), se integraron insignias (`Chips`) coloreadas dinámicamente según el tipo elemental del Pokémon y se añadieron estados visuales de carga y manejo de errores amigables para el usuario.

### Mejora 2: Filtrado Dinámico en Tiempo Real y Llenado del Spinner / Dropdown
- **Problema detectado:** La búsqueda requería recargas manuales y el selector de tipos tenía opciones estáticas limitadas o sin sincronización con la lista visible.
- **Solución implementada:** Se implementó un buscador reactivo en tiempo real vinculado al `ViewModel` y se configuró el llenado dinámico del selector de tipos (`Spinner` / `ExposedDropdownMenuBox`) directamente desde los endpoints de tipos de PokéAPI, permitiendo combinar filtros por nombre y categoría elemental de forma instantánea.

### Mejora 3: Estrategia de Caché Local y Actualización de Datos
- **Problema detectado:** Cada vez que el usuario navegaba entre pantallas o rotaba el dispositivo, la aplicación volvía a descargar toda la información desde el servidor, generando latencia y consumo innecesario de datos móviles.
- **Solución implementada:** Se implementó una política *Cache-First* en el `Repository` y configuración de caché HTTP/local que almacena las respuestas de la API. Al abrir la app, los datos se cargan inmediatamente desde la memoria local y solo se sincronizan con el servidor cuando los registros son inexistentes o el usuario solicita una actualización.

---

## 📲 5. Implementación: Material 3, Material You y Evidencias

### Aplicación de Material 3 y Material You
Se habilitó **Dynamic Color** (`DynamicColors.applyToActivitiesIfAvailable` / `dynamicLightColorScheme` y `dynamicDarkColorScheme`) para dispositivos con **Android 12 (API 31) o superior**, permitiendo que la aplicación extraiga automáticamente la paleta cromática del fondo de pantalla del usuario. Asimismo, se definieron esquemas de color personalizados de respaldo para versiones anteriores y soporte nativo completo para **Tema Claro (Light Mode)** y **Tema Oscuro (Dark Mode)** utilizando componentes oficiales de Material 3 (`TopAppBar`, `SearchBar`, `Card`, `AssistChip` y `ExposedDropdownMenuBox`).

### Capturas de Pantalla (Emulador / Dispositivo Real)

| Tema Claro (Light Mode) | Tema Oscuro (Dark Mode) | Material You (Color Dinámico) |
| :---: | :---: | :---: |
| ![App Light](docs/app_light.png) | ![App Dark](docs/app_dark.png) | ![App Dynamic](docs/app_material_you.png) |

| Funcionamiento de Filtros / Spinner | Vista de Detalle del Pokémon |
| :---: | :---: |
| ![App Filtros](docs/app_filtros.png) | ![App Detalle](docs/app_detalle.png) |

---

## ⚙️ 6. Instalación y Ejecución

1. Clona este repositorio:
   ```bash
   git clone [https://github.com/alexrexjh/Evaluacion3-pokemon-.git](https://github.com/alexrexjh/Evaluacion3-pokemon-.git)