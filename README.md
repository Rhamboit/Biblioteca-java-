# Biblioteca-java-
Parcial segundo corte
# Parcial de Programación: Sistema de Gestión de Biblioteca

Este proyecto implementa un sistema básico de gestión de biblioteca en Java, centrado en el manejo de usuarios, materiales bibliográficos (libros) y la administración de préstamos y multas.

## I. Diseño del Sistema y Clases Principales

El proyecto sigue un diseño orientado a objetos (POO) estructurado en dos paquetes principales: `modelo` y `servicio`.

### Paquete `modelo` (Estructura de Datos)

Define las entidades principales del sistema:

* **`MaterialBibliografico`**: Clase base con atributos comunes (`id`, `titulo`, `autor`, `disponible`).
* **`Libro`**: Extiende a `MaterialBibliografico` (herencia). Añade el atributo específico `isbn`.
* **`Usuario`**: Contiene información básica (`id`, `nombre`) y gestiona una lista de sus préstamos.
* **`Prestamo`**: Registra la transacción entre un `Usuario` y un `MaterialBibliografico`. Almacena las fechas de préstamo, devolución esperada y real, y calcula la multa.

### Paquete `servicio` (Lógica de Negocio)

* **`Biblioteca`**: Clase central que gestiona el inventario, la lista de usuarios y los préstamos. Implementa toda la lógica de negocio del sistema (préstamos, devoluciones, mostrar multas).

## II. Funcionalidad Implementada

El sistema ofrece un menú interactivo a través de la clase `Main` con las siguientes operaciones:

| Opción | Funcionalidad | Descripción |
| :--- | :--- | :--- |
| **1** | Inventario | Muestra todos los materiales bibliográficos cargados y su estado de disponibilidad. |
| **2** | Préstamo | Permite prestar un material, verificando disponibilidad. La duración del préstamo es de **7 días**. |
| **3** | Devolución | Registra la devolución de un material, actualiza su disponibilidad y activa el cálculo de multa si aplica. |
| **4** | Multas | Muestra un listado de todos los préstamos que han generado una multa pendiente (multa > 0.0). |

## III. Lógica de Multas

El cálculo de multas se maneja en el método `devolver()` de la clase `Prestamo`:

* Se utiliza `java.time.LocalDate` para el manejo de fechas.
* Si la fecha de devolución real excede la fecha de devolución esperada, se calcula el retraso en días (`ChronoUnit.DAYS.between`).
* La tarifa de multa es de **1.0 unidad por cada día de retraso**.
