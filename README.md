# 🌋 Llanquihue Tour App

Sistema de gestión de servicios turísticos y entidades de la agencia en la Región de Los Lagos

*Aventura entre volcanes, lagos, gastronomía y patrimonio cultural del sur de Chile* 🌊

---

## 📑 Contenido

- Descripción
- Conceptos aplicados
- Estructura del proyecto
- Clases e interfaces
- Diagrama de clases
- Funcionalidades
- Cómo ejecutar
- Ejemplo de salida
- Mejoras futuras
- Autora

---

## 📋 Descripción

**Llanquihue Tour App** es una aplicación desarrollada en **Java 23** que permite gestionar los servicios turísticos de una agencia de la Región de Los Lagos y las entidades que participan en ellos (guías, proveedores, colaboradores externos y vehículos), aplicando los principios de la Programación Orientada a Objetos.

El proyecto tiene dos partes:

- **Servicios turísticos:** una jerarquía de clases (rutas gastronómicas, excursiones culturales y paseos lacustres) que reutiliza código mediante herencia.
- **Entidades registrables:** guías, proveedores, colaboradores externos y vehículos comparten la interfaz `Registrable`. Esto permite guardarlos en una misma colección, recorrerlos con polimorfismo y diferenciarlos con `instanceof`.

La interfaz gráfica, construida con **Swing (`JFrame`, `JTabbedPane` y `JPanel`)**, permite ingresar entidades mediante formularios y consultar lo registrado.

---

## 🧠 Conceptos aplicados

| Concepto | Aplicación |
|-----------|-----------|
| 🧱 Programación Orientada a Objetos | Modelación de servicios y entidades de la agencia |
| 👨‍👩‍👧 Herencia | `Guia`, `Proveedor` y `ColaboradorExterno` heredan de `Persona`; los servicios heredan de `ServicioTuristico`; los formularios heredan de `PanelFormulario` |
| 🔌 Interfaces | `Registrable` define el contrato `mostrarResumen()`, que implementan clases sin relación de herencia directa (`Persona` y `Vehiculo`) |
| 🔄 Polimorfismo | Cada objeto de la colección `ArrayList<Registrable>` ejecuta su propio `mostrarResumen()` |
| 🔍 `instanceof` y downcasting | `GestorEntidades` identifica el tipo real de cada entidad y aplica lógica propia (guía senior/junior, bus/vehículo pequeño, etc.) |
| 📦 Clases abstractas | `PanelFormulario` y `PanelFormularioPersona` definen la base de los formularios; cada subclase implementa `crearEntidad()` |
| 🔒 Encapsulamiento | Atributos privados y acceso mediante getters/setters con validación |
| 🛡️ Excepciones | `RutInvalidoException` (verificada) para RUT con formato incorrecto y `IllegalArgumentException` para datos inválidos |
| 🖥️ Interfaz gráfica | Swing con `JTabbedPane`, `JPanel`, `GridBagLayout` y `JOptionPane` |
| 📝 Text Blocks | Formato de salida amigable en `toString()` |

---

## 🗂️ Estructura del proyecto

```text
repo-Llanquihue-Tour-App/
│
├── src/
│   ├── model/
│   │   ├── Registrable.java          (interfaz)
│   │   ├── Persona.java
│   │   ├── Guia.java
│   │   ├── Proveedor.java
│   │   ├── ColaboradorExterno.java
│   │   ├── Vehiculo.java
│   │   ├── Direccion.java
│   │   ├── Rut.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── ExcursionCultural.java
│   │   ├── PaseosLacustres.java
│   │   ├── Tour2.java
│   │   └── Parada.java
│   │
│   ├── data/
│   │   ├── GestorEntidades.java      (colección ArrayList<Registrable>)
│   │   ├── GestorServicios.java
│   │   └── GestorDatos2.java
│   │
│   ├── ui/
│   │   ├── Main.java
│   │   ├── VentanaPrincipal.java
│   │   ├── PanelFormulario.java      (abstracta)
│   │   ├── PanelFormularioPersona.java (abstracta)
│   │   ├── PanelGuia.java
│   │   ├── PanelColaborador.java
│   │   ├── PanelVehiculo.java
│   │   └── PanelListado.java
│   │
│   └── util/
│       └── RutInvalidoException.java
│
└── resources/                        (archivos .txt de carga de datos)
```

---

## 🧩 Clases e interfaces
### Paquete `model`

| Clase / interfaz | Tipo | Descripción |
|------------------|------|-------------|
| `Registrable` | Interfaz | Contrato con el método `mostrarResumen()` |
| `Persona` | Clase | Datos comunes de una persona (nombre, apellido, RUT, email, teléfono, dirección). Implementa `Registrable` |
| `Guia` | Clase (extiende `Persona`) | Idiomas, años de experiencia y especialidades |
| `Proveedor` | Clase (extiende `Persona`) | Empresa, tipo de servicio y código |
| `ColaboradorExterno` | Clase (extiende `Persona`) | Empresa, especialidad y tarifa |
| `Vehiculo` | Clase | Patente, marca y capacidad. Implementa `Registrable` sin heredar de `Persona` |
| `Direccion`, `Rut` | Clases | Objetos de valor; `Rut` valida el formato al crearse |
| `ServicioTuristico` | Clase | Superclase de los servicios turísticos |
| `RutaGastronomica`, `ExcursionCultural`, `PaseosLacustres` | Clases (extienden `ServicioTuristico`) | Servicios con atributos propios |
| `Tour2`, `Parada` | Clases | Tour con itinerario, guía y proveedor |

### Paquete `data`

| Clase | Descripción |
|-------|-------------|
| `GestorEntidades` | Administra un `ArrayList<Registrable>`. Recorre la colección con `for-each` y usa `instanceof` para diferenciar el tipo de cada entidad |
| `GestorServicios` | Administra los servicios turísticos |
| `GestorDatos2` | Carga datos desde archivos de `resources` |

Métodos principales de `GestorEntidades`:

- `agregar(Registrable)`: agrega una entidad a la colección.
- `obtenerResumenes()`: polimorfismo; cada entidad ejecuta su `mostrarResumen()`.
- `obtenerDetallePorTipo()`: `instanceof` y downcasting con lógica distinta para cada tipo.
- `contarPorTipo()`: cuenta guías, proveedores, colaboradores y vehículos.
- `cargarDatosEjemplo()`: carga una entidad de cada tipo para pruebas.

### Paquete `ui`

| Clase | Descripción |
|-------|-------------|
| `Main` | Muestra los servicios y las entidades por consola, y abre la ventana |
| `VentanaPrincipal` | `JFrame` con pestañas; todas comparten un mismo `GestorEntidades` |
| `PanelFormulario` | Base abstracta de los formularios (campos, botones Guardar/Limpiar, errores) |
| `PanelFormularioPersona` | Agrega los campos comunes de una persona |
| `PanelGuia`, `PanelColaborador`, `PanelVehiculo` | Formularios concretos; implementan `crearEntidad()` |
| `PanelListado` | Muestra resúmenes, detalle por tipo y conteo; permite cargar datos de ejemplo |

---

## 🧩 Diagrama de clases

### Entidades registrables

```mermaid
classDiagram

class Registrable{
    <<interface>>
    +mostrarResumen() String
}

class Persona{
    -String nombre
    -String apellido
    -Direccion direccion
    -Rut rut
    -String email
    -String telefono
}

class Guia{
    -List~String~ idiomas
    -int aniosExperiencia
    -List~String~ especialidades
}

class Proveedor{
    -String empresa
    -String tipoDeServicio
    -String codigo
}

class ColaboradorExterno{
    -String empresa
    -String especialidad
    -double tarifa
}

class Vehiculo{
    -String patente
    -String marca
    -int capacidad
}

class GestorEntidades{
    -ArrayList~Registrable~ entidades
    +agregar(Registrable)
    +obtenerResumenes() String
    +obtenerDetallePorTipo() String
    +contarPorTipo() String
}

Registrable <|.. Persona
Registrable <|.. Vehiculo
Persona <|-- Guia
Persona <|-- Proveedor
Persona <|-- ColaboradorExterno
GestorEntidades o-- Registrable
```

### Servicios turísticos

```mermaid
classDiagram

class ServicioTuristico{
    -String nombre
    -String duracion
    -boolean incluyeSeguro
}

class RutaGastronomica{
    -String cocinaDestacada
    -int cantidadParadas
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

### Interfaz gráfica

```mermaid
classDiagram

class PanelFormulario{
    <<abstract>>
    #crearEntidad() Registrable
}

class PanelFormularioPersona{
    <<abstract>>
}

JPanel <|-- PanelFormulario
PanelFormulario <|-- PanelFormularioPersona
PanelFormulario <|-- PanelVehiculo
PanelFormularioPersona <|-- PanelGuia
PanelFormularioPersona <|-- PanelColaborador
JPanel <|-- PanelListado
JFrame <|-- VentanaPrincipal
```

---

## ✅ Funcionalidades

### Interfaz común para entidades distintas

Guías, proveedores, colaboradores externos y vehículos implementan `Registrable`, por lo que conviven en una misma colección aunque no todos compartan superclase.

### Recorrido polimórfico

`obtenerResumenes()` recorre la colección y cada objeto ejecuta su propio `mostrarResumen()`.

### Lógica diferenciada con `instanceof`

`obtenerDetallePorTipo()` identifica el tipo real de cada entidad y accede a sus métodos exclusivos:

- **Guía:** se clasifica como senior (5 años o más) o junior.
- **Proveedor:** muestra la empresa, el servicio y el código.
- **Colaborador externo:** muestra la tarifa por servicio.
- **Vehículo:** se clasifica como bus (15 pasajeros o más) o vehículo pequeño.

### Ingreso de datos por formularios

La ventana principal tiene una pestaña por tipo de entidad (**Guía**, **Vehículo** y **Colaborador externo**). Cada formulario valida los datos y muestra un cuadro de error si algo es inválido (campo vacío, número incorrecto o RUT con formato inválido).

### Consulta de lo registrado

La pestaña **Registradas** muestra los resúmenes, el detalle por tipo y el conteo. También permite cargar datos de ejemplo.

### Servicios turísticos

`GestorServicios` administra y muestra rutas gastronómicas, excursiones culturales y paseos lacustres, cada uno con atributos propios.

---

## 🚀 Cómo ejecutar

### Requisitos

- Java 23
- IntelliJ IDEA

### Pasos

1. Clonar o abrir el proyecto en IntelliJ IDEA.
2. Verificar que `src` esté marcada como carpeta de código fuente y que el SDK sea Java 23.
3. Ejecutar la interfaz gráfica de una de estas formas:
    - **Solo la interfaz:** ejecutar `VentanaPrincipal` (tiene su propio `main`).
    - **Consola + interfaz:** ejecutar `Main`. Imprime en consola los servicios y las entidades de ejemplo, y luego abre la ventana.
4. En la ventana:
    - Completar uno de los formularios (**Guía**, **Vehículo** o **Colaborador externo**) y pulsar **Guardar**.
    - Abrir la pestaña **Registradas** para ver los resúmenes.
    - Usar **Detalle por tipo** y **Conteo por tipo** para ver la lógica con `instanceof`.
    - Si se quiere probar sin escribir datos, pulsar **Cargar datos de ejemplo**.

---

## 🖥️ Ejemplo de salida

### Resúmenes (polimorfismo)

```text
[GUÍA] Ana Soto | Idiomas: Español, Inglés | Experiencia: 5 años | Especialidades: Trekking, Volcanes
...
[VEHÍCULO] Patente: ABCD12 | Marca: Mercedes-Benz | Capacidad: 19 pasajeros
```

### Detalle por tipo (`instanceof`)

```text
Guía Ana Soto: guía senior, habla 2 idioma(s)
Vehículo ABCD12: bus para 19 pasajeros
```

### Conteo por tipo

```text
Guías: 1 | Proveedores: 1 | Colaboradores externos: 1 | Vehículos: 1
```

### Servicio turístico

```text
======== SERVICIO TURÍSTICO ========
Nombre          : Ruta Sabores del Sur
Duración        : 4 horas
Incluye seguro  : Sí

======== RUTA GASTRONÓMICA ========
Cocina destacada       : Cocina Chilota
Cantidad paradas       : 5
Incluye almuerzo       : Sí
====================================
```

---

## 🔮 Mejoras futuras

- [ ] Listado por tipo dentro de cada pestaña de formulario.
- [ ] Formulario para registrar proveedores.
- [ ] Búsqueda y filtros sobre la colección.
- [ ] Persistencia de datos en archivos.
- [ ] Gestión de reservas.
- [ ] Incorporación de JUnit 5.
- [ ] Generar un `.jar` ejecutable.

---

## 👩‍💻 Autora

**Madeleine Alizet Vergara Saldivia**

Estudiante de Analista Programador Computacional.

Proyecto desarrollado para la asignatura de Desarrollo Orientado a Objetos aplicando conceptos de:

- Herencia
- Interfaces
- Polimorfismo
- Estructuras dinámicas (`ArrayList`)
- Interfaces gráficas con Swing
- Programación Orientada a Objetos en Java 23