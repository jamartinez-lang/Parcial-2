(The file `d:\Examen Entornos\README.md` exists, but is empty)
# Sistema de Gestión de Empleados

Proyecto de ejemplo para gestionar empleados en Java. Incluye una clase `Empleado`, una clase de gestión `Empleados`, un `enum` de cargos (`Cargo`) y utilidades (`Constantes`).

## Información de autoría y versión

- Autor: (autor no especificado)
- Versión: 1.0.0

Si deseas que añada tu nombre y datos de contacto, indícamelos y los incorporo.

## Estructura del repositorio

- `src/main/java/com/example/` — código fuente principal
	- `Empleado.java` — modelo de empleado (nombre, cargo, salario) con validaciones.
	- `Empleados.java` — clase de gestión que guarda la lista y operaciones (dar de alta, aumentar salario, mostrar listado).
	- `Cargo.java` — enum con los cargos permitidos.
	- `Constantes.java` — textos y números fijos usados en la aplicación.
	- `SistemaGestionEmpleados.java` — aplicación principal (`main`).
- `src/test/java/com/example/EmpleadoTest.java` — pruebas JUnit 5 para validación de atributos (caja negra).
- `TESTING.md` — análisis de caja negra con tablas de casos válidos y no válidos.
- `pom.xml` — descriptor Maven (configurado para JUnit 5).

También hay utilidades y pruebas auxiliares durante el desarrollo.

## Explicación del código

- `Empleado`: valida en constructor y setters que el `nombre` no sea nulo, no vacío y tenga al menos dos palabras; que `cargo` sea no nulo y pertenezca al enum `Cargo`; y que `salario` sea numérico, no negativo y no inferior al convenio (`Constantes.SALARIO_MINIMO_CONVENIO`). Lanza `IllegalArgumentException` para entradas inválidas.
- `Empleados`: mantiene una lista dinámica (`ArrayList<Empleado>`) y ofrece métodos `darAlta`, `aumentarSalario(porcentaje)` y `mostrarListado()`.
- `Cargo`: enum con los cargos permitidos y utilidades para conversión desde texto.
- `Constantes`: centraliza los textos fijos y el umbral del convenio salarial.

## Cómo compilar y ejecutar

Requisitos: JDK 17+ (java/javac) y, para ejecutar tests con Maven, Maven instalado.

Compilar clases (sin Maven):

```powershell
cd "d:\Examen Entornos"
javac -d out src/main/java/com/example/*.java
```

Ejecutar la aplicación:

```powershell
java -cp out com.example.SistemaGestionEmpleados
```

Ejecutar pruebas con Maven (recomendado):

```powershell
cd "d:\Examen Entornos"
mvn test
```

Si no tienes Maven instalado se puede ejecutar un runner alternativo (se uso durante el desarrollo) que valida las reglas de negocio; te puedo indicar cómo usarlo.

## Testing

Los tests de JUnit 5 están en `src/test/java/com/example/EmpleadoTest.java` y cubren los casos definidos en `TESTING.md` (casos válidos y no válidos). Algunos casos relacionados con parsing/entrada (por ejemplo salario como texto) están documentados como no aplicables a la capa de dominio y aparecen marcados como `@Disabled`.

## Notas y posibles mejoras

- Externalizar textos para internacionalización (`ResourceBundle`).
- Sustituir `Constantes` por ficheros de propiedades para traducción.
- Añadir una capa de entrada (parser/CLI) que normalice cargos desde texto y maneje errores de parsing (permite convertir pruebas N5/N6 en casos testables).
- Integrar un gestor de dependencias y CI (GitHub Actions) para ejecutar tests automáticamente.

Si quieres que implemente alguna de estas mejoras ahora, dime cuál y la hago.
