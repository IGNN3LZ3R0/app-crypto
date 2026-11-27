# App Crypto

Aplicación Android desarrollada en Kotlin que permite consultar información del mercado de criptomonedas mediante la API de CoinGecko. Cuenta con una interfaz construida con Jetpack Compose y permite explorar criptomonedas, consultar tendencias, revisar información detallada y administrar favoritos.

## 🚀 Características principales

- **Listado de criptomonedas:** consulta información de diferentes criptomonedas del mercado.
- **Búsqueda:** permite localizar criptomonedas por nombre.
- **Tendencias:** visualización de criptomonedas destacadas y tendencias del mercado.
- **Detalle de criptomonedas:** consulta información individual de cada moneda.
- **Favoritos:** permite guardar y administrar criptomonedas favoritas.
- **Interfaz moderna:** navegación mediante menú inferior y pantallas desarrolladas con Jetpack Compose.
- **Carga de imágenes:** visualización de imágenes mediante Coil.
- **Consumo de API REST:** integración con CoinGecko mediante Retrofit y OkHttp.

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Kotlin.
- **Plataforma:** Android.
- **Interfaz:** Jetpack Compose y Material 3.
- **Arquitectura de interfaz:** ViewModel y StateFlow.
- **Navegación:** Navigation Compose.
- **Consumo de API:** Retrofit y OkHttp.
- **Conversión JSON:** Gson.
- **Imágenes:** Coil.
- **Almacenamiento local:** SharedPreferences.
- **API externa:** CoinGecko.

## 🏗️ Estructura general

```text
app/
└── src/
    └── main/
        ├── java/
        │   └── com/epn/criptoapi/
        │       ├── data/
        │       ├── ui/
        │       └── ...
        └── AndroidManifest.xml
```

La aplicación organiza sus funcionalidades mediante componentes de interfaz, repositorios, servicios de comunicación con la API y ViewModels para gestionar los estados de la aplicación.

## ⚙️ Requisitos

- Android Studio.
- JDK 11 o compatible con la configuración de Gradle.
- Android SDK 35 o superior.
- Conexión a Internet.
- API Key de CoinGecko Demo.

## ▶️ Configuración y ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/IGNN3LZ3R0/app-crypto.git
```

2. Abrir el proyecto desde Android Studio.

3. Sincronizar las dependencias de Gradle.

4. Configurar una API Key válida de CoinGecko para las solicitudes del proyecto.

5. Ejecutar la aplicación en un dispositivo o emulador compatible.

**Importante:** no publicar API Keys ni credenciales personales en el repositorio. La clave debe configurarse localmente y no compartirse mediante GitHub.

## 📡 API utilizada

La aplicación consume servicios de [CoinGecko API](https://www.coingecko.com/en/api), que proporcionan información relacionada con el mercado de criptomonedas.

## 👨‍💻 Autor

**Lenin Gabriel Proaño Chamba**

Tecnólogo Superior en Desarrollo de Software.

- GitHub: [IGNN3LZ3R0](https://github.com/IGNN3LZ3R0)
- LinkedIn: [Perfil profesional](https://www.linkedin.com/in/f4ram-uk-7b161130b/)
- Correo: leningabrielpro@gmail.com
  
