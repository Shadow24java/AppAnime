# Guía de Solución de Problemas - Conexión Android con Backend

## Problemas Comunes y Soluciones

### 1. Error: "Unable to resolve host" o "UnknownHostException"

**Causa**: La URL no es correcta o no se puede resolver.

**Solución**:
- **Para Emulador Android**: Usa `http://10.0.2.2:8090/api/`
- **Para Dispositivo Físico**: 
  1. Encuentra tu IP local:
     - Windows: Abre CMD y ejecuta `ipconfig` → Busca "IPv4 Address"
     - Mac/Linux: Ejecuta `ifconfig` o `ip addr` → Busca "inet"
  2. Usa esa IP: `http://TU_IP:8090/api/` (ejemplo: `http://192.168.1.100:8090/api/`)
  3. **IMPORTANTE**: El dispositivo Android y tu PC deben estar en la misma red WiFi

### 2. Error: "Connection refused" o "ConnectException"

**Causa**: El servidor Spring Boot no está corriendo o el puerto está bloqueado.

**Solución**:
1. Verifica que el servidor Spring Boot esté corriendo:
   ```bash
   # Deberías ver algo como:
   # "Tomcat started on port(s): 8090 (http)"
   ```

2. Prueba la conexión desde el navegador:
   - Abre: `http://localhost:8090/api/peliculas` (desde tu PC)
   - O: `http://TU_IP:8090/api/peliculas` (desde otro dispositivo en la red)

3. Verifica el firewall:
   - Windows: Permite el puerto 8090 en el Firewall de Windows
   - Asegúrate de que el firewall no esté bloqueando las conexiones entrantes

### 3. Error: "SocketTimeoutException"

**Causa**: El servidor no responde a tiempo.

**Solución**:
- Verifica que el servidor esté respondiendo correctamente
- Aumenta el timeout en `ApiClient` (ya está configurado a 30 segundos)
- Verifica la velocidad de tu red

### 4. Error: "Cleartext HTTP traffic not permitted"

**Causa**: Android bloquea HTTP (no HTTPS) por defecto en versiones recientes.

**Solución**:
Añade esto en `AndroidManifest.xml` dentro de `<application>`:
```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

### 5. No se ven logs en Logcat

**Solución**:
1. Añade la dependencia de logging en `build.gradle`:
```gradle
implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'
```

2. El `ApiClient_MEJORADO.java` ya incluye logging automático

3. En Android Studio, abre Logcat y filtra por "ApiClient" o "MainActivity"

### 6. La app se cierra (crash) al hacer la petición

**Causa**: Probablemente falta alguna dependencia o hay un error en el código.

**Solución**:
1. Verifica que todas las dependencias estén en `build.gradle`:
```gradle
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
implementation 'com.google.code.gson:gson:2.10.1'
implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'
```

2. Verifica los permisos en `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

3. Revisa Logcat para ver el error exacto

## Pasos de Diagnóstico

### Paso 1: Verificar que el servidor funciona
```bash
# Desde tu PC, prueba en el navegador:
http://localhost:8090/api/peliculas

# Deberías ver un JSON (aunque esté vacío [])
```

### Paso 2: Verificar la IP correcta
```bash
# Windows:
ipconfig

# Mac/Linux:
ifconfig
# o
ip addr
```

### Paso 3: Probar desde otro dispositivo
- Abre el navegador en tu teléfono (misma red WiFi)
- Ve a: `http://TU_IP:8090/api/peliculas`
- Si funciona aquí, funcionará en la app Android

### Paso 4: Verificar logs en Android Studio
1. Abre Logcat en Android Studio
2. Filtra por "ApiClient" o "MainActivity"
3. Busca mensajes de error específicos
4. El interceptor de logging mostrará las peticiones HTTP completas

### Paso 5: Verificar CORS en el backend
El backend ya tiene `CorsConfig.java` que permite todas las conexiones, pero verifica que esté funcionando.

## Código de Prueba Rápida

Si quieres probar la conexión sin la UI, añade esto en `MainActivity.onCreate()`:

```java
// Prueba rápida de conexión
new Thread(() -> {
    try {
        java.net.URL url = new java.net.URL("http://10.0.2.2:8090/api/peliculas");
        java.net.HttpURLConnection connection = (java.net.HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();
        int responseCode = connection.getResponseCode();
        Log.d(TAG, "Código de respuesta: " + responseCode);
    } catch (Exception e) {
        Log.e(TAG, "Error en prueba de conexión", e);
    }
}).start();
```

## Checklist Final

- [ ] Servidor Spring Boot está corriendo en puerto 8090
- [ ] Puedo acceder a `http://localhost:8090/api/peliculas` desde el navegador
- [ ] Conozco mi IP local (ipconfig/ifconfig)
- [ ] El dispositivo Android está en la misma red WiFi que mi PC
- [ ] `AndroidManifest.xml` tiene permisos de Internet
- [ ] `AndroidManifest.xml` tiene `usesCleartextTraffic="true"`
- [ ] Todas las dependencias están en `build.gradle`
- [ ] La URL en `ApiClient` es correcta para mi caso (emulador o físico)
- [ ] Puedo ver logs en Logcat

## Si Nada Funciona

1. Prueba con Postman o curl desde tu PC:
   ```bash
   curl http://localhost:8090/api/peliculas
   ```

2. Verifica que el backend esté escuchando en todas las interfaces:
   - En `application.properties`, verifica que no haya restricciones de host

3. Prueba con un emulador primero (más fácil que dispositivo físico)

4. Verifica que no haya un proxy o VPN interfiriendo

