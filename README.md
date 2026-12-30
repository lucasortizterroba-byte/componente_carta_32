# Componente Carta - JavaFX

**Versión:** 1.0.0  
**Tecnología:** JavaFX  
**Paquete:** `es.lortter1909.pr32.carta`

## 1. Descripción

Componente gráfico reutilizable desarrollado con JavaFX que representa una carta de un juego.

Permite mostrar el anverso y el reverso, seleccionar y desactivar cartas, modificar sus propiedades y gestionar eventos de interacción.

## 2. Características principales

- Visualización del anverso y reverso.
- Selección mediante un clic.
- Cambio de cara mediante doble clic.
- Personalización del nombre, nivel, coste de energía, potencia y descripción.
- Personalización del color del reverso.
- Carga de imágenes.
- Estado desactivado con reducción de opacidad.
- Eventos propios para selección, volteo y arrastre.

## 3. Tecnologías utilizadas

- Java 25.
- JavaFX 25.
- FXML.
- Gradle.
- JUnit 5.
- TestFX.
- IntelliJ IDEA.
- Scene Builder.

## 4. Instalación e integración

### 4.1. Descargar el componente

Descargar el archivo `carta-component-1.0.0.jar` desde la sección Releases del repositorio de GitHub.

### 4.2. Añadirlo a un proyecto Gradle

Copiar el JAR dentro de la carpeta `libs` del proyecto e incluir esta dependencia en `build.gradle`:

```kotlin
dependencies {
    implementation(files("libs/carta-component-1.0.0.jar"))
}
```

El proyecto que lo utilice también debe tener configurados los módulos JavaFX necesarios.

### 4.3. Importarlo en Scene Builder

1. Abrir Scene Builder.
2. Acceder a Library → JAR/FXML Manager.
3. Seleccionar la opción para añadir un JAR desde el sistema de archivos.
4. Elegir `carta-component-1.0.0.jar`.
5. Comprobar que aparece en la categoría Custom.
6. Arrastrar el componente Carta al lienzo.

## 5. API del componente

### 5.1. Propiedades configurables

| Propiedad | Tipo | Valor

## Capturas de pantalla

### Reverso de la carta
![Reverso de la carta](docs/capturas/adelante.png)

### Anverso de la carta
![Anverso de la carta](docs/capturas/atras.png)

### Carta seleccionada
![Carta seleccionada](docs/capturas/seleccionada.png)

### Carta desactivada
![Carta desactivada](docs/capturas/desactivada.png)