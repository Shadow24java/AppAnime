# Checklist Rápido - Verificar Conexión

## ✅ Antes de Probar en Android

### 1. Verificar Servidor Backend
```bash
# El servidor debe estar corriendo y mostrar:
# "Tomcat started on port(s): 8090 (http)"
```

### 2. Probar desde Navegador (PC)
Abre en tu navegador:
```
http://localhost:8090/api/peliculas
```
**Debe mostrar**: `[]` (array vacío) o un JSON con películas

### 3. Obtener tu IP Local

**Windows:**
```cmd
ipconfig
```
Busca "IPv4 Address" → Ejemplo: `192.168.1.100`

**Mac/Linux:**
```bash
ifconfig
# o
ip addr
```
Busca "inet" → Ejemplo: `192.168.1.100`

### 4. Probar desde Navegador del Teléfono
- Conecta tu teléfono a la misma WiFi que tu PC
- Abre navegador en el teléfono
- Ve a: `http://TU_IP:8090/api/peliculas`
- **Si funciona aquí, funcionará en la app**

## ✅ Configuración en Android

### 1. Dependencias en build.gradle
```gradle
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
implementation 'com.squareup.okhttp3:okhttp:4.11.0'
implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'
implementation 'com.google.code.gson:gson:2.10.1'
```

### 2. Permisos en AndroidManifest.xml
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

### 3. usesCleartextTraffic en AndroidManifest.xml
```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

### 4. URL en ApiClient.java

**Para Emulador:**
```java
private static final String BASE_URL = "http://10.0.2.2:8090/api/";
```

**Para Dispositivo Físico:**
```java
private static final String BASE_URL = "http://192.168.1.100:8090/api/";
// ⚠️ Cambia 192.168.1.100 por TU IP real
```

## ✅ Verificar Logs

1. Abre **Logcat** en Android Studio
2. Filtra por: `ApiClient` o `MainActivity`
3. Deberías ver:
   - `Retrofit inicializado con URL: http://...`
   - `Iniciando petición a: http://...`
   - Si hay error, verás el mensaje completo

## 🔍 Errores Comunes

| Error | Solución |
|-------|----------|
| `UnknownHostException` | URL incorrecta. Verifica la IP |
| `Connection refused` | Servidor no está corriendo o puerto bloqueado |
| `Cleartext HTTP traffic not permitted` | Añade `usesCleartextTraffic="true"` |
| `SocketTimeoutException` | Servidor no responde. Verifica que esté corriendo |
| No se ven logs | Añade dependencia `logging-interceptor` |

## 🚀 Prueba Rápida

Si todo está bien configurado:
1. Ejecuta la app
2. Presiona "Cargar Películas"
3. Deberías ver en Logcat las peticiones HTTP completas
4. Si hay error, el mensaje te dirá exactamente qué falla

