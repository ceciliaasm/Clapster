# Clapster

Aplicación Android para llevar el registro de las películas que has visto: catálogo con portadas, ficha de cada película, valoración con estrellas, búsqueda y perfil con estadísticas.

> Proyecto de [asignatura / módulo] · Autoría: [nombre y apellidos] · Entrega: 13 de diciembre de 2026

---

## Qué hace la app

- **Pantalla de inicio** con el logotipo y dos opciones: registrarse o iniciar sesión.
- **Registro** con validaciones: campos obligatorios, correo con formato válido, contraseña de al menos 6 caracteres y comprobación de que el nombre de usuario y el correo no estén ya en uso.
- **Inicio de sesión** que comprueba la contraseña cifrada. La sesión se recuerda: al volver a abrir la app se entra directamente al catálogo.
- **Catálogo** en cuadrícula de 3 columnas con las portadas de las películas.
- **Ficha de película** con portada, título, año, duración, director, géneros y sinopsis.
- **Valoración con estrellas** (admite medias estrellas) desde la ficha. Si ya has valorado esa película, la valoración se actualiza en vez de duplicarse.
- **Búsqueda** (botón "+" de la barra inferior) que filtra las películas por título mientras se escribe.
- **Perfil** con el nombre de usuario, el número de películas valoradas y la nota media, además de la opción de cerrar sesión.

## Tecnologías

| Pieza | Para qué se usa |
|---|---|
| Android Studio y **Java** | Entorno y lenguaje |
| **Room** (sobre SQLite) | Base de datos local en el propio móvil |
| **RecyclerView** y adaptadores | Listas y cuadrículas (catálogo y resultados de búsqueda) |
| **CardView** | Portadas con esquinas redondeadas |
| **SharedPreferences** | Guardar quién ha iniciado sesión |
| **ExecutorService** | Ejecutar las consultas a la base de datos en segundo plano |
| ConstraintLayout, LinearLayout, ScrollView | Diseño de las pantallas |

Tipografías: Bebas Neue (títulos) y DM Sans (resto de textos).

## Estructura del proyecto

```
app/src/main/java/com/example/clapster/
├── data/
│   ├── entity/   Pelicula, Usuario, Resena, Genero, PeliculaGenero
│   ├── dao/      PeliculaDao, UsuarioDao, ResenaDao, GeneroDao, PeliculaGeneroDao
│   └── db/       AppDatabase, DatosPrueba
├── ui/           InicioActivity, RegistroActivity, LoginActivity, CatalogoActivity,
│                 FichaActivity, BuscarActivity, PerfilActivity,
│                 PeliculaAdapter, ResultadoAdapter
└── util/         Seguridad, Sesion
```

- **Entity:** cada clase describe una tabla de la base de datos.
- **DAO:** interfaz con las operaciones de cada tabla (guardar, buscar, contar...). Room genera su código.
- **AppDatabase:** punto de entrada a la base de datos; solo existe una instancia compartida por toda la app.
- **Seguridad:** cifrado de contraseñas y comprobación al iniciar sesión.
- **Sesion:** guarda y recupera el usuario que ha iniciado sesión.

## Modelo de datos

| Tabla | Campos |
|---|---|
| `usuarios` | id, nombreUsuario (único), correo (único), contrasena (cifrada), usuarioFp, bio, web |
| `peliculas` | id, titulo, sinopsis, portada, duracion, fechaEstreno, director |
| `generos` | id, nombre (único) |
| `pelicula_genero` | peliculaId, generoId (clave primaria formada por los dos) |
| `resenas` | id, usuarioId, peliculaId, estrellas, texto, fechaVista, vistaDeNuevo, spoilers, favorita |

Relaciones:

- Un usuario tiene muchas reseñas y una película tiene muchas reseñas (**uno a muchos**, con claves foráneas).
- Una película tiene varios géneros y un género tiene varias películas (**muchos a muchos**, resuelto con la tabla `pelicula_genero`).
- Si se borra un usuario o una película, se borran también sus reseñas (`CASCADE`).

Algunos campos (`texto`, `vistaDeNuevo`, `spoilers`, `favorita`, `usuarioFp`, `bio`, `web`) están preparados en la base de datos para ampliar la app, pero todavía no se usan en pantalla.

## Flujo de la app

```
Inicio ──► Registro ──► (volver) ──► Iniciar sesión ──► Catálogo ──► Ficha ──► Valorar
                                                          │
                                                          ├── "+" ──► Búsqueda ──► Ficha
                                                          └── Perfil ──► Cerrar sesión ──► Inicio
```

## Cómo ejecutarla

1. Abre la carpeta del proyecto con **Android Studio**.
2. Espera a que termine la sincronización de Gradle.
3. Elige un emulador (el proyecto se ha probado en un *Medium Phone* con API 37) o conecta un móvil Android.
4. Pulsa **Run** (triángulo verde).
5. En la primera ejecución, **regístrate** con un usuario y una contraseña y entra.

No necesita conexión a internet.

### Datos de prueba

Al abrir el catálogo por primera vez, si la base de datos está vacía, la app carga unas películas de ejemplo con sus géneros (Los juegos del hambre, Turning Red y Gente que conocemos en vacaciones, entre otras). Las portadas están en `res/drawable`.

Para **empezar de cero** (borrar usuarios, reseñas y datos de prueba), desinstala la app del emulador y vuelve a ejecutarla.

## Seguridad

- Las contraseñas **no se guardan en texto normal**: se guarda una "sal" aleatoria junto con la huella SHA-256 de `sal + contraseña`. Al iniciar sesión se recalcula la huella y se compara.
- Si el usuario o la contraseña no coinciden, el mensaje es siempre el mismo ("Usuario o contraseña incorrectos"), para no revelar qué usuarios existen.
- Antes de guardar una valoración se comprueba que el usuario de la sesión sigue existiendo en la base de datos.

## Limitaciones y mejoras futuras

- Los datos se guardan **solo en el móvil**: no hay servidor, así que los usuarios no se comparten entre dispositivos.
- El cifrado de contraseñas es válido para un proyecto académico; en una app real se usaría un algoritmo específico como bcrypt o Argon2.
- La búsqueda distingue acentos ("Amélie" no se encuentra escribiendo "amelie").
- Ideas pendientes: reels, listas personales, diario con fecha y texto de la reseña, favoritas, búsquedas recientes, pantalla de ajustes, catálogo desde una API externa y soporte de series.
