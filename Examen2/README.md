# PaniniSupport

Prueba de concepto (PoC) de aplicación Android para gestionar tickets de soporte relacionados con la distribución del álbum oficial de la Copa Mundial FIFA 2026 de Panini.

---

## Descripción general

La app centraliza las solicitudes de soporte interno de la empresa Panini, reemplazando el flujo actual basado en correos y hojas de cálculo. Permite crear tickets, ver su detalle, cambiar su estado y prioridad, y controlar funcionalidades mediante Feature Flags — todo funcionando con datos simulados sin necesidad de un backend.

---

## Cómo ejecutar

1. Abrir el proyecto en Android Studio (Electric Eel o superior).
2. Sincronizar Gradle (`File → Sync Project with Gradle Files`).
3. Ejecutar en un emulador o dispositivo físico con Android 7.0+ (API 24).
4. Iniciar sesión con las siguientes credenciales:

```
Email:    agent@panini.com
Password: panini2026
```

No se requiere backend — la app funciona completamente con datos simulados.

---

## Tecnologías utilizadas

| Capa | Tecnología |
|------|-----------|
| Lenguaje | Kotlin |
| UI | Jetpack Compose + Material3 |
| Arquitectura | MVVM |
| Navegación | Navigation Compose |
| Estado | StateFlow + ViewModel |
| Networking (preparado) | Retrofit 2 + Gson |
| Base de datos | Mock en memoria (MutableStateFlow) |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 36 |

---

## Estructura del repositorio

```
Examen2/
├── app/                    Proyecto Android
├── contracts/
│   └── tickets-api.yaml    Contrato REST (OpenAPI 3.0)
├── docs/
│   └── architecture.pdf    Documentación técnica
├── video/
│   └── DEMO.md             Enlace al video demo
└── README.md
```

---

## Pantallas

| Pantalla | Descripción |
|----------|-------------|
| Login | Autenticación simulada |
| Ticket List | Listado reactivo de tickets ordenados por prioridad |
| Ticket Detail | Detalle completo con cambio de estado y prioridad |
| Create Ticket | Formulario para registrar nuevos tickets |
| Settings | Toggles para habilitar/deshabilitar Feature Flags |

---

## Consideraciones técnicas para otros desarrolladores

**Agregar datos mock:** los tickets iniciales están en `TicketRepository.kt` dentro de la función `initialMockTickets()`.

**Conectar el backend real:** solo hay que modificar los métodos de `TicketRepository` para que llamen a `apiService` en vez de operar sobre el `MutableStateFlow` local. Los ViewModels, pantallas y navegación no requieren ningún cambio.

**Agregar un Feature Flag nuevo:** añadir una línea en `core/FeatureFlags.kt` y usarla donde corresponda en la UI.

**Credenciales hardcodeadas:** el login simulado está en `LoginViewModel.kt`. Al conectar el backend real, reemplazar esa validación por la llamada a `apiService.login()`.
