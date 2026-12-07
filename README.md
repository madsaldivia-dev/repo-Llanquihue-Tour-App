# 🌋 Llanquihue Tour App

Sistema de gestión de servicios turísticos de la Región de Los Lagos

*Aventura entre volcanes, lagos, gastronomía y patrimonio cultural del sur de Chile* 🌊

---

## 📑 Contenido

- Descripción
- Conceptos aplicados
- Estructura del proyecto
- Diagrama de clases
- Funcionalidades
- Cómo ejecutar
- Ejemplo de salida
- Mejoras futuras
- Autora

---

## 📋 Descripción

**Llanquihue Tour App** es una aplicación desarrollada en **Java 23** que permite gestionar distintos tipos de servicios turísticos utilizando los principios de la Programación Orientada a Objetos.

El sistema modela experiencias turísticas representativas de la Región de Los Lagos mediante una jerarquía de clases que permite reutilizar código y especializar comportamientos a través de la herencia.

Actualmente el sistema incorpora diferentes servicios turísticos, cada uno con características propias, permitiendo mostrar información detallada sobre actividades gastronómicas, culturales y recreativas.

---

## 🧠 Conceptos aplicados

| Concepto | Aplicación |
|-----------|-----------|
| 🧱 Programación Orientada a Objetos | Modelación de servicios turísticos |
| 👨‍👩‍👧 Herencia | Las clases especializadas heredan de ServicioTuristico |
| 🔄 Polimorfismo | Uso de métodos sobrescritos para mostrar información |
| 🔒 Encapsulamiento | Atributos privados y acceso mediante getters/setters |
| 📝 Sobreescritura | Implementación de métodos toString() y mostrarInformacion() |
| 📦 Abstracción | Representación de distintos tipos de servicios turísticos |
| ✅ Buenas prácticas | Organización en paquetes y reutilización de código |
| 📝 Text Blocks | Formato de salida amigable por consola |

---

## 🗂️ Estructura del proyecto

```text
Llanquihue-TourApp/

│
├── src/
│
├── model/
│   ├── ServicioTuristico.java
│   ├── RutaGastronomica.java
│   ├── ExcursionCultural.java
│   └── PaseosLacustres.java
│
├── data/
│   └── GestorServicios.java
│
└── ui/
    └── Main.java
```

---

## 🧩 Diagrama de clases

```mermaid
classDiagram

class ServicioTuristico{
    -String nombre
    -String duracion
    -boolean incluyeSeguro
}

class RutaGastronomica{
    -String cocinaDestacada
    -int cantidadDegustaciones
    -boolean incluyeAlmuerzo
}

class ExcursionCultural{
    -String tematicaCultural
    -String lugarHistorico
    -boolean incluyeMuseo
}

class PaseosLacustres{
    -String tipoEmbarcacion
    -String duracionNavegacion
    -boolean incluyeGuia
}

ServicioTuristico <|-- RutaGastronomica
ServicioTuristico <|-- ExcursionCultural
ServicioTuristico <|-- PaseosLacustres
```

---

## ✅ Funcionalidades

### Mostrar servicios turísticos

La aplicación permite visualizar distintos tipos de servicios turísticos disponibles.

### Diferenciar tipos de experiencias

Cada categoría incorpora atributos propios:

- Ruta Gastronómica
- Excursión Cultural
- Paseo Lacustre

### Aplicar herencia

Las clases especializadas reutilizan los atributos comunes definidos en ServicioTuristico.

### Mostrar información detallada

Cada servicio presenta una salida personalizada mediante métodos sobrescritos.

### Gestión centralizada

La clase GestorServicios administra la creación y visualización de los servicios turísticos.

---

## 🚀 Cómo ejecutar

### Requisitos

- Java 23
- IntelliJ IDEA

### Pasos

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que todas las clases se encuentren en sus respectivos paquetes.
3. Ejecutar la clase Main.
4. Revisar la salida en consola.

---

## 🖥️ Ejemplo de salida

```text
======== SERVICIO TURÍSTICO ========
Nombre          : Ruta Sabores del Sur
Duración        : 4 horas
Incluye seguro  : Sí

======== RUTA GASTRONÓMICA ========
Cocina destacada      : Cocina Chilota
Cantidad degustaciones: 5
Incluye almuerzo      : Sí
====================================
```

```text
======== SERVICIO TURÍSTICO ========
Nombre          : Circuito Patrimonial de Chiloé
Duración        : 3:30 horas
Incluye seguro  : Sí

======== EXCURSIÓN CULTURAL ========
Temática cultural : Cultura Chilota
Lugar histórico   : Iglesias Patrimoniales de Chiloé
Incluye museo     : Sí
====================================
```

```text
======== SERVICIO TURÍSTICO ========
Nombre              : Navegación Todos los Santos
Duración            : 2 horas
Incluye seguro      : Sí

======== PASEO LACUSTRE ========
Tipo embarcación     : Catamarán
Duración navegación  : 120 minutos
Incluye guía         : Sí
===============================
```

---

## 🔮 Mejoras futuras

- [ ] Menú interactivo por consola.
- [ ] Agregar más tipos de servicios turísticos.
- [ ] Búsqueda por nombre.
- [ ] Filtros por duración.
- [ ] Persistencia de datos en archivos.
- [ ] Integración con JavaFX.
- [ ] Incorporación de JUnit 5.
- [ ] Gestión de reservas.

---

## 👩‍💻 Autora

**Madeleine Alizet Vergara Saldivia**

Estudiante de Analista Programador Computacional.

Proyecto desarrollado para la asignatura de Programación Orientada a Objetos aplicando conceptos de:

- Herencia
- Polimorfismo
- Encapsulamiento
- Sobreescritura de métodos
- Organización modular
- Programación Orientada a Objetos en Java 23
