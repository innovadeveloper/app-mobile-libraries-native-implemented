---

# 📘 README – Compilación de librerías nativas en Android Studio

Este proyecto utiliza **NDK + CMake** para compilar código **C++** en Android y generar librerías nativas (`.so`).

---

## 🔹 1. Compilar el código nativo

Ejecutar en la raíz del proyecto:

```bash
# Limpiar compilaciones previas
./gradlew clean

# Compilar en modo debug
./gradlew assembleDebug

# O compilar en modo release
./gradlew assembleRelease
```

Esto invoca automáticamente **CMake** y genera los ficheros `.so` para las arquitecturas definidas en `abiFilters` (`arm64-v8a`, `armeabi-v7a`, etc.).

---

## 🔹 2. Buscar los ficheros `.so`

Para localizar todas las librerías compiladas:

```bash
find ./build/intermediates -name "*.so"
```

Ejemplo de salida (simplificado):

```
build/intermediates/cxx/Debug/.../obj/arm64-v8a/libnativelibrary.so
build/intermediates/merged_native_libs/debug/.../lib/arm64-v8a/libnativelibrary.so
build/intermediates/stripped_native_libs/debug/.../lib/arm64-v8a/libnativelibrary.so
```

---

## 🔹 3. Directorios importantes de salida

Durante el proceso de compilación, Gradle/NDK genera varias versiones del `.so` en diferentes directorios:

| Directorio                                                                | Descripción                                                                     |
| ------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| **`cxx/Debug/.../obj/`**                                                  | 📦 Librería compilada directamente por CMake/NDK (versión cruda, sin procesar). |
| **`library_jni/.../copyDebugJniLibsProjectOnly/`**                        | Copia de las librerías **solo del proyecto local**.                             |
| **`library_and_local_jars_jni/.../copyDebugJniLibsProjectAndLocalJars/`** | Copia que incluye librerías del proyecto + dependencias locales.                |
| **`merged_native_libs/.../mergeDebugNativeLibs/out/`**                    | ✅ Versión **fusionada final**, la que se empaqueta en el APK/AAB.               |
| **`stripped_native_libs/.../stripDebugDebugSymbols/out/`**                | ✂️ Versión optimizada con símbolos de depuración eliminados (APK final).        |

---

## 🔹 4. Exportar la librería

Si necesitas usar la librería en otro proyecto sin recompilar:

1. Copia el `.so` desde `merged_native_libs/.../out/lib/<ABI>/libnativelibrary.so`.
2. Pégalo en tu nuevo proyecto bajo:

```
app/src/main/jniLibs/arm64-v8a/libnativelibrary.so
app/src/main/jniLibs/armeabi-v7a/libnativelibrary.so
```

Android Studio reconocerá automáticamente esas librerías en tiempo de compilación.

---

📌 **Recomendación:** usa siempre la salida de `merged_native_libs` para exportar, ya que es la más cercana a lo que va dentro del APK/AAB.

---
