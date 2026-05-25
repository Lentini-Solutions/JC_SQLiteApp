# JCSQLiteApp

Aplicación Android escrita en **Kotlin** con **Jetpack Compose** que demuestra cómo construir una pequeña aplicación de gestión de parques (CRUD) utilizando **SQLite** como mecanismo de almacenamiento local.

El proyecto tiene un enfoque didáctico: muestra cómo separar responsabilidades por dominio, cómo persistir datos sin depender de servicios externos y cómo aplicar buenas prácticas de UX como el *pull to refresh* y la simulación de latencia para representar de forma realista una carga de datos.

---

## Características principales

- **CRUD completo** sobre la entidad `Park` (crear, leer, actualizar y eliminar).
- **Persistencia local** con SQLite mediante `SQLiteOpenHelper`. La base de datos vive dentro del dispositivo, sin necesidad de red ni de backend.
- **Interfaz declarativa** construida íntegramente con Jetpack Compose y Material 3.
- **Pull to refresh** para recargar la lista de parques manualmente.
- **Simulación de delay (~2 segundos)** al cargar la información, para representar una experiencia más cercana a una llamada real a base de datos o red.
- **Diálogo de confirmación** reutilizable para acciones destructivas (eliminación).
- **Observador del ciclo de vida** que refresca los datos automáticamente al volver a la pantalla principal (`ON_RESUME`).

---

## Separación de responsabilidades por dominio

El código está organizado en paquetes que reflejan la responsabilidad de cada componente, manteniendo el dominio aislado de la UI y de los detalles de almacenamiento:

```
app/src/main/java/com/example/jcsqliteapp/
├── MainActivity.kt          # Punto de entrada y orquestación de la pantalla principal
├── AddActivity.kt           # Pantalla de alta de un nuevo parque
│
├── model/                   # Capa de dominio: entidades puras del negocio
│   └── Park.kt
│
├── sqlite/                  # Capa de persistencia: acceso a la base de datos local
│   ├── DatabaseHelper.kt    # Operaciones CRUD sobre SQLite
│   └── Constants.kt         # Nombres de tabla, columnas y versión de la DB
│
├── screens/                 # Capa de presentación: pantallas completas
│   ├── MainScreen.kt
│   ├── AddScreen.kt
│   └── ItemPark.kt
│
├── components/              # Componentes Compose reutilizables
│   ├── CustomDIalog.kt
│   └── Checkbox.kt
│
├── fakedata/                # Datos de previsualización y utilidades de simulación
│   └── FakeUtils.kt         # Previews + simulateDelayLong() para emular latencia
│
└── ui/theme/                # Tema, tipografía y paleta de colores
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

Esta organización facilita el mantenimiento: si se quisiera reemplazar SQLite por Room, por una base remota o por un servicio REST, solamente habría que tocar el paquete `sqlite/` (o sustituirlo por uno equivalente) sin afectar a las pantallas ni al modelo de dominio.

---

## Almacenamiento con SQLite

La persistencia se resuelve íntegramente en local mediante `SQLiteOpenHelper`. La base de datos `Parks_DB` se crea automáticamente al primer arranque y contiene una única tabla `entity_park` con las columnas `id`, `name` e `isFavorite`.

Todas las operaciones (inserción, lectura, actualización y borrado) están encapsuladas en `DatabaseHelper`, que actúa como única puerta de entrada al almacenamiento local. Esto evita filtrar detalles del esquema o de la API de SQLite hacia las capas superiores.

---

## Buenas prácticas aplicadas

- **Aislamiento por capas**: el modelo no conoce a la base de datos, las pantallas no manipulan cursores ni SQL, y los componentes son independientes de su contexto de uso.
- **State hoisting en Compose**: las pantallas reciben el estado y las acciones como parámetros, lo que mejora la testeabilidad y permite reutilizarlas en `@Preview`.
- **Uso de `key` en `LazyColumn`** para que Compose detecte correctamente los cambios sobre cada elemento de la lista.
- **Refresco reactivo al ciclo de vida**: la lista se recarga al volver a la pantalla principal usando un `LifecycleEventObserver`.
- **Simulación de latencia** mediante `simulateDelayLong()` para representar de forma realista una operación asíncrona (~2 segundos) al cargar datos.
- **Confirmación obligatoria** antes de borrar un registro, mediante un diálogo reutilizable.

---

## Pull to refresh

La pantalla principal incluye un `PullToRefreshBox` que permite recargar manualmente la lista de parques deslizando hacia abajo.

> **Importante:** el gesto de *pull to refresh* debe realizarse **debajo del título** de la pantalla, sobre el área de la lista. Si se intenta arrastrar desde la parte superior (sobre el título o el divisor), el gesto **no se detectará** y el refresco no ocurrirá, ya que el `PullToRefreshBox` solamente está activo dentro del área que contiene el listado.

Durante el refresco se ejecuta `simulateDelayLong()` para representar una espera realista antes de volver a consultar la base de datos.

---

## Requisitos

- Android Studio (versión compatible con AGP / Kotlin Compose configurados en `libs.versions.toml`).
- JDK 11.
- `minSdk = 26`, `targetSdk = 36`.

## Ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Ejecutar la configuración `app` sobre un emulador o un dispositivo físico con Android 8.0 o superior.

---

## Licencia

Este proyecto se distribuye bajo una licencia **estrictamente educativa**. No se permite su uso comercial ni su utilización fuera del ámbito académico o de aprendizaje. Para más detalles ver el archivo [LICENSE](./LICENSE).
