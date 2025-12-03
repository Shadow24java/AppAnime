# Guía para Crear Proyecto Android y Conectar con Backend

## Paso 1: Crear el Proyecto Android en Android Studio

1. Abre Android Studio
2. Selecciona **File → New → New Project**
3. Elige **Empty Activity**
4. Configuración:
   - **Name**: `CineApp` (o el nombre que prefieras)
   - **Package name**: `com.joange.cineapp`
   - **Language**: Java (o Kotlin si prefieres)
   - **Minimum SDK**: API 24 (Android 7.0) o superior
   - **Build configuration**: Gradle (Groovy)

## Paso 2: Configurar Dependencias en build.gradle

Abre el archivo `app/build.gradle` y añade estas dependencias:

```gradle
dependencies {
    // ... otras dependencias existentes ...
    
    // Retrofit para peticiones HTTP
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    
    // Gson para serialización JSON
    implementation 'com.google.code.gson:gson:2.10.1'
    
    // RecyclerView para listas
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    
    // CardView para tarjetas
    implementation 'androidx.cardview:cardview:1.0.0'
    
    // Material Design
    implementation 'com.google.android.material:material:1.10.0'
}
```

## Paso 3: Añadir Permiso de Internet en AndroidManifest.xml

Abre `app/src/main/AndroidManifest.xml` y añade:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

También añade `android:usesCleartextTraffic="true"` en la etiqueta `<application>` si usas HTTP (no HTTPS):

```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

## Paso 4: Estructura de Carpetas

Crea estas carpetas en `app/src/main/java/com/joange/cineapp/`:

- `model/` - Modelos de datos
- `api/` - Interfaces de API
- `service/` - Servicios/cliente Retrofit
- `adapter/` - Adaptadores para RecyclerView
- `ui/` - Activities y Fragments

## Paso 5: Configurar la URL Base

**IMPORTANTE**: 
- No uses `localhost` o `127.0.0.1` desde el emulador o dispositivo físico
- Usa la IP local de tu máquina (ejemplo: `192.168.1.100`)
- Para encontrar tu IP en Windows: `ipconfig` en CMD
- Para encontrar tu IP en Mac/Linux: `ifconfig` o `ip addr`

## Paso 6: Probar la Conexión

1. Asegúrate de que el servidor Spring Boot esté corriendo en el puerto 8090
2. Verifica que el dispositivo/emulador pueda alcanzar tu IP
3. Prueba primero con Postman o un navegador: `http://TU_IP:8090/api/peliculas`

## Notas Importantes

- El servidor debe estar en la misma red WiFi que tu dispositivo Android
- Si usas emulador Android, puedes usar `10.0.2.2` en lugar de `localhost` para acceder al host
- Para dispositivos físicos, usa la IP real de tu máquina

