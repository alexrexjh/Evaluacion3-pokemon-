# 📱 PokéDex Android - Práctica de Interfaces Móviles

![Android](https://img.shields.io/badge/Platform-Android-green.svg)
![Material Design 3](https://img.shields.io/badge/Design-Material%203%20%2F%20You-blue.svg)
![Status](https://img.shields.io/badge/Status-Completado-brightgreen.svg)

## 👤 Información del Estudiante
* **Nombre completo:** [Martinez Millan Alexander]
* **Matrícula / No. Control:** [236020045]
* **Materia:** [Diseño y Desarrollo de Interfaces Móviles]
* **Docente:** [Gustavo Moises Romero Gonzalez]
* **Fecha de entrega:** [05/12/2026]

---

## 📖 1. Descripción del Proyecto
[Breve descripción de la aplicación PokéDex desarrollada, su propósito, el consumo de la API (ej. PokéAPI) y las herramientas utilizadas en Android Studio (Kotlin/Java, Jetpack Compose o XML).]

---

## 🧠 2. Investigación y Arquitectura
### Arquitectura de Software
[Describe el patrón de arquitectura utilizado, por ejemplo: **MVVM (Model-View-ViewModel)**, Clean Architecture, manejo de hilos con Coroutines/Retrofit, etc.]

* **Capa de Datos:** [Ej. Retrofit, Room / Caché local]
* **Capa de Dominio / Lógica:** [Ej. ViewModels, Casos de uso]
* **Capa de Presentación (UI):** [Ej. Fragments / Activities / Jetpack Compose]

### Diagrama de Arquitectura / Flujo de Navegación
> 💡 *Nota: Sube tus imágenes a una carpeta `docs/` o `assets/` en este mismo repositorio y enlázalas aquí.*

![Diagrama de Arquitectura](docs/arquitectura.png)

---

## 🎨 3. Proceso de Diseño (UX/UI)

### 3.1. Bocetos (Sketches)
[Breve explicación de las ideas iniciales y distribución básica pensada para las pantallas principal y de detalle.]

| Pantalla Principal (Lista) | Pantalla de Detalle |
| :---: | :---: |
| ![Sketch Home](docs/sketch_home.png) | ![Sketch Detalle](docs/sketch_detail.png) |

### 3.2. Esquemas Estructurales (Wireframes)
[Descripción de la jerarquía visual, estructura de componentes y flujo de interacción en escala de grises.]

| Wireframe Lista | Wireframe Filtros / Búsqueda | Wireframe Detalle |
| :---: | :---: | :---: |
| ![Wireframe 1](docs/wireframe_1.png) | ![Wireframe 2](docs/wireframe_2.png) | ![Wireframe 3](docs/wireframe_3.png) |

### 3.3. Maquetado Visual (Mockups)
[Descripción de la propuesta visual de alta fidelidad, paleta de colores, tipografía e iconografía aplicada.]

| Mockup Pantalla Principal | Mockup Pantalla de Detalle |
| :---: | :---: |
| ![Mockup Home](docs/mockup_home.png) | ![Mockup Detalle](docs/mockup_detail.png) |

---

## 🚀 4. Propuestas de Mejora Implementadas

A partir del análisis del proyecto base, se implementaron las siguientes **3 mejoras**:

### Mejora 1: [Ej. Rediseño de Interfaz y Experiencia de Usuario]
* **Problema detectado:** [Describe qué carencia tenía la interfaz original.]
* **Solución implementada:** [Explica qué componentes M3, animaciones, estados de carga o mejoras visuales agregaste.]

### Mejora 2: [Ej. Filtrado Dinámico y Llenado de Spinner / Dropdown]
* **Problema detectado:** [Describe cómo funcionaba antes la búsqueda o el selector de tipos/generaciones.]
* **Solución implementada:** [Explica cómo optimizaste el filtrado en tiempo real y la carga dinámica de opciones desde la API.]

### Mejora 3: [Ej. Estrategia de Caché y Actualización de Datos]
* **Problema detectado:** [Describe el problema de consumo excesivo de red o lentitud al recargar datos.]
* **Solución implementada:** [Explica cómo implementaste el almacenamiento en caché (ej. OkHttp Cache, Room, DataStore) y la sincronización con el servidor.]

---

## 📲 5. Implementación: Material 3, Material You y Evidencias

### Aplicación de Material 3 y Material You
[Explica cómo implementaste los temas dinámicos (*Dynamic Color* en Android 12+), el soporte para Modo Claro/Oscuro y qué componentes de Material 3 utilizaste (`SearchBar`, `Card`, `Chip`, `ExposedDropdownMenuBox`, `TopAppBar`, etc.).]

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
   git clone https://github.com/[tu-usuario]/[nombre-de-tu-repo].git
   ```
2. Abre el proyecto en **Android Studio** (versión recomendada: Ladybug / Koala o superior).
3. Sincroniza el proyecto con los archivos **Gradle**.
4. Ejecuta la aplicación en un emulador o dispositivo físico con **Android 8.0 (API 26)** o superior *(Android 12+ recomendado para visualizar Material You)*.

---

## 📚 7. Referencias y Recursos
* [PokéAPI - The RESTful Pokémon API](https://pokeapi.co/)
* [Material Design 3 Guidelines](https://m3.material.io/)
* [Android Developers Documentation](https://developer.android.com/)