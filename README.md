# Componente Carta

Componente personalizado reutilizable desarrollado con JavaFX para la práctica 3.2 de Desarrollo de Interfaces.

## Características

- Componente visual de carta desarrollado con JavaFX.
- Interfaz definida mediante FXML.
- Imágenes y recursos incluidos en el proyecto.
- Propiedades configurables: nombre, nivel, coste de energía, potencia, descripción, imagen y color del reverso.
- Selección y desactivación de cartas.
- Cambio entre la cara frontal y el reverso.
- Pruebas automatizadas con JUnit 5 y TestFX.

## Tecnologías

- Java 25
- JavaFX 25
- Gradle
- JUnit 5
- TestFX

## Compilar y ejecutar las pruebas

Desde la terminal, en la carpeta raíz del proyecto:

```powershell
.\gradlew clean test
```

## Generar el JAR

```powershell
.\gradlew clean jar
```

El archivo generado se encuentra en:

`build/libs/carta-component-1.0.0.jar`

## Estructura del componente

El componente principal es `Carta`, incluido en el paquete:

`es.lortter1909.pr32.carta`

Su interfaz FXML y sus imágenes se incluyen como recursos dentro del JAR.

## Autor

Lucas Ortiz Terroba