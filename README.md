# 🌋 Llanquihue Tour App

### Sistema de gestión de tours turísticos de la Región de Los Lagos

*Aventura entre volcanes, lagos y paisajes únicos del sur de Chile* 🌊

---

## 📑 Contenido

- Descripción
- Conceptos aplicados
- Estructura del proyecto
- Diagrama de clases
- Archivos de datos
- Funcionalidades
- Cómo ejecutar
- Ejemplo de salida
- Mejoras futuras
- Autora

---

## 📋 Descripción

**Llanquihue Tour App** es una aplicación desarrollada en **Java 23** que permite gestionar información turística mediante Programación Orientada a Objetos.

El sistema carga datos desde archivos de texto y construye automáticamente objetos relacionados entre sí, permitiendo representar de forma realista la información de tours turísticos, guías, proveedores y paradas.

La aplicación almacena los datos en distintos archivos `.txt` y, durante la lectura, establece las relaciones necesarias entre las entidades utilizando códigos y RUT.

Posteriormente el sistema permite:

- Mostrar todos los tours disponibles.
- Visualizar información completa de cada tour.
- Relacionar tours con guías turísticos.
- Relacionar tours con proveedores.
- Relacionar tours con múltiples paradas.
- Validar información durante la carga de los archivos.
- Manejar errores sin detener la ejecución.

---

## 🧠 Conceptos aplicados

| Concepto | Aplicación |
|-----------|-----------|
| 🧱 Programación Orientada a Objetos | Representación de entidades del sistema |
| 👨‍👩‍👧 Herencia | Guia y Proveedor heredan de Persona |
| 🔄 Asociación | Tour se relaciona con Guia y Proveedor |
| 📦 Composición | Tour posee una lista de Paradas |
| 🔒 Encapsulamiento | Uso de atributos privados |
| 📂 Lectura de archivos | BufferedReader y FileReader |
| 📋 Colecciones | ArrayList y List |
| ⚠️ Manejo de excepciones | try-catch personalizados |
| ✅ Validaciones | Verificación de RUT y datos |
| 📝 Text Blocks | Formato de salida con """ |

---

## 🗂️ Estructura del proyecto

```text
Llanquihue-TourApp/
│
├── resources/
│   ├── guias.txt
│   ├── proveedores.txt
│   ├── paradas.txt
│   └── tours.txt
│
├── src/
│   ├── model/
│   │   ├── Persona.java
│   │   ├── Guia.java
│   │   ├── Proveedor.java
│   │   ├── Direccion.java
│   │   ├── Rut.java
│   │   ├── Parada.java
│   │   └── Tour2.java
│   │
│   ├── data/
│   │   └── GestorDatos2.java
│   │
│   └── ui/
│       └── Main.java
│
└── README.md
```

---

## 🧩 Diagrama de clases

```mermaid
classDiagram

class Persona{
    -String nombre
    -String apellido
    -Direccion direccion
    -Rut rut
    -String email
    -String telefono
}

class Guia{
    -List idiomas
    -int aniosExperiencia
    -List especialidades
}

class Proveedor{
    -String empresa
    -String tipoDeServicio
    -String codigo
}

class Parada{
    -String lugar
    -String horaEstimada
    -String descripcion
    -String codigo
}

class Tour2{
    -String codigo
    -String nombre
    -String descripcion
    -Double precioBase
    -Guia guiaTuristico
    -Proveedor proveedor
    -List<Parada> itinerario
}

Persona <|-- Guia
Persona <|-- Proveedor

Tour2 --> Guia
Tour2 --> Proveedor
Tour2 --> Parada
```

---

## 📂 Archivos de datos

### guias.txt

```text
12345678-9;Juan;Perez;Los Carrera;123;Puerto Varas;Los Lagos;juan@gmail.com;987654321;Español,Inglés;5;Turismo Aventura,Naturaleza
```

### proveedores.txt

```text
PROV001;12345678-9;Carlos;Gonzalez;Av Los Lagos;123;Puerto Varas;Los Lagos;carlos@turismosur.cl;987111111;Turismo Sur;Transporte Turistico
```

### paradas.txt

```text
PAR001;Puerto Varas;08:00;Punto de encuentro y bienvenida
PAR002;Saltos del Petrohue;09:30;Recorrido por los saltos de agua
PAR003;Lago Todos los Santos;11:00;Tiempo libre para fotografias
```

### tours.txt

```text
TOUR001;Ruta Lagos y Volcanes;Tour panoramico por la cuenca del Lago Llanquihue;35000;12345678-9;PROV001;PAR001,PAR002,PAR003
```

---

## ✅ Funcionalidades

### Mostrar tours

La aplicación permite cargar y mostrar toda la información asociada a cada tour.

### Relacionar entidades

Durante la lectura:

- El RUT permite encontrar al guía asociado.
- El código del proveedor permite encontrar al proveedor correspondiente.
- Los códigos de las paradas permiten construir el itinerario.

### Mostrar itinerario

Cada tour incluye una lista de paradas que forman parte de la experiencia turística.

### Validar información

Se verifican los datos antes de crear los objetos.

---

## ✅ Validaciones implementadas

| Validación | Acción |
|------------|---------|
| Línea vacía | Se omite |
| Cantidad incorrecta de campos | Se informa y continúa |
| Archivo inexistente | Se captura IOException |
| RUT inválido | Se informa y continúa |
| Código inexistente | No se agrega a la relación |
| Datos nulos | Se descartan |

---

## ⚠️ Manejo de excepciones

La aplicación implementa:

- IOException
- NumberFormatException
- RutInvalidoException

Estas excepciones permiten continuar la ejecución aun cuando existan registros incorrectos.

---

## 🚀 Cómo ejecutar

### Requisitos

- Java 23
- IntelliJ IDEA

### Pasos

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que exista la carpeta `resources`.
3. Confirmar que los archivos `.txt` contengan información válida.
4. Ejecutar la clase `Main`.
5. Revisar la salida en consola.

---

## 🖥️ Ejemplo de salida

```text
========== TOUR ==========
Código      : TOUR001
Nombre      : Ruta Lagos y Volcanes
Descripción : Tour panorámico por la cuenca del Lago Llanquihue
Precio Base : 35000

======== GUÍA ========
Nombre           : Juan
Apellido         : Perez
Idiomas          : Español, Inglés
Años experiencia : 5
Especialidades   : Turismo Aventura, Naturaleza
=====================

======== PROVEEDOR ========
Código           : PROV001
Empresa          : Turismo Sur
Tipo de servicio : Transporte Turístico
===========================

========== PARADA ==========
Código          : PAR001
Lugar           : Puerto Varas
Hora estimada   : 08:00
Descripción     : Punto de encuentro y bienvenida
============================

========== PARADA ==========
Código          : PAR002
Lugar           : Saltos del Petrohue
Hora estimada   : 09:30
Descripción     : Recorrido por los saltos de agua
============================

========== PARADA ==========
Código          : PAR003
Lugar           : Lago Todos los Santos
Hora estimada   : 11:00
Descripción     : Tiempo libre para fotografías
============================
```

---

## 🔮 Mejoras futuras

- [ ] Menú interactivo por consola.
- [ ] Búsqueda avanzada de tours.
- [ ] Ordenamiento por precio.
- [ ] Persistencia de datos.
- [ ] Escritura de nuevos registros.
- [ ] Integración con JavaFX.
- [ ] Incorporación de JUnit 5.
- [ ] Gestión de reservas de clientes.

---

## 👩‍💻 Autora

### Madeleine Alizet Vergara Saldivia

Estudiante de Analista Programador Computacional.

Proyecto desarrollado para la asignatura de Programación Orientada a Objetos aplicando conceptos de:

- Herencia
- Asociación
- Composición
- Encapsulamiento
- Lectura de archivos
- Manejo de excepciones
- Programación Orientada a Objetos en Java 23
