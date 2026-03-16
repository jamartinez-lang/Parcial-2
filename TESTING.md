# Análisis de Caja Negra — Clase Empleado

Fecha: 2026-03-16

Objetivo: Analizar mediante pruebas de caja negra los tres atributos de la clase `Empleado` (nombre, cargo, salario). Se definen criterios de aceptación, casos válidos y no válidos para cubrir entradas normales, límites y errores comunes.

Suposiciones razonables (si desea, pueden ajustarse):
- Convenio salarial mínimo aceptable (umbral): 15.000 (anual). Esta cifra es una suposición para el análisis; sustituir por el valor real si procede.

## Criterios de aceptación

- Nombre: no vacío; debe contener más de una palabra (al menos dos tokens separados por espacios no vacíos). Se aceptan letras, acentos y espacios intermedios; se recortarán espacios al inicio/final.
- Cargo: debe pertenecer a la lista de cargos permitidos definida en la aplicación (enum `Cargo`): {Desarrollador, Diseñadora, Gerente}.
- Salario: no vacío; numérico; no negativo; y mayor o igual que el convenio salarial (>= 15.000).

---

## 1) Tabla de análisis de parámetros

| Parámetro | Tipo esperado | Dominio | Restricciones / Criterios de aceptación | Comentarios |
|---|---:|---|---|---|
| nombre | String | Cadenas de texto Unicode | No vacío; al menos dos palabras (p. ej. "Ana López"); trim de espacios | Admitir acentos y caracteres internacionales |
| cargo | Enum/String | Valores permitidos en `Cargo` | Debe coincidir exactamente con uno de los cargos definidos (case-insensitive si la UI lo normaliza) | Valores esperados: Desarrollador, Diseñadora, Gerente |
| salario | Número (double/decimal) | >= 0 | Numérico; no negativo; >= convenio (15.000) | Rechazar texto no numérico; aceptar valores decimales |

---

## 2) Tabla de casos válidos

| ID | Nombre | Cargo | Salario | Resultado esperado |
|---:|---|---|---:|---|
| V1 | "Ana María" | Desarrollador | 50000.00 | Aceptado: empleado creado/actualizado correctamente |
| V2 | "María López" | Diseñadora | 15000.00 | Aceptado: salario en el límite del convenio (aceptado) |
| V3 | "Pedro Gómez" | Gerente | 60000 | Aceptado: empleado creado correctamente |
| V4 | " Ana María López " (con espacios) | Desarrollador | 20000 | Aceptado: trim de espacios y válido (más de una palabra) |
| V5 | "José Luís" | Gerente | 15000.0 | Aceptado: valor numérico exacto en umbral, decimales permitidos |

Notas: los cargos deben ser los definidos en `Cargo`. En la UI se puede normalizar la entrada (p. ej. `Cargo.fromNombre(...)`) para admitir mayúsculas/minúsculas.

---

## 3) Tabla de casos no válidos

| ID | Nombre | Cargo | Salario | Tipo de fallo esperado / Mensaje sugerido |
|---:|---|---|---:|---|
| N1 | "" (vacío) | Desarrollador | 30000 | Rechazado: "Nombre inválido: no puede estar vacío y debe contener al menos dos palabras" |
| N2 | "Juan" (una sola palabra) | Desarrollador | 30000 | Rechazado: "Nombre inválido: debe contener al menos dos palabras" |
| N3 | "  " (solo espacios) | Diseñadora | 20000 | Rechazado: "Nombre inválido: no puede estar vacío" |
| N4 | "Ana López" | "Director" (no en enum) | 40000 | Rechazado: "Cargo inválido: debe ser uno de: Desarrollador, Diseñadora, Gerente" |
| N5 | "María Pérez" | "desarrollador" (si no se normaliza) | 30000 | Rechazado si la comprobación es case-sensitive; recomendado: normalizar/aceptar case-insensitive |
| N6 | "Pedro Gómez" | Gerente | "treinta mil" (texto) | Rechazado: "Salario inválido: debe ser numérico" |
| N7 | "Ana López" | Desarrolladora (typo) | 18000 | Rechazado: cargo no válido (typo en texto) |
| N8 | "María López" | Diseñadora | -1000 | Rechazado: "Salario inválido: no puede ser negativo" |
| N9 | "Luis Fernández" | Desarrollador | 10000 | Rechazado: "Salario inválido: por debajo del convenio mínimo (>= 15000)" |
| N10 | null (nombre nulo) | Desarrollador | 25000 | Rechazado: manejo de nulls — tratar como inválido (misma regla que vacío) |
| N11 | "Ana López" | null (cargo nulo) | 25000 | Rechazado: "Cargo inválido: no puede ser nulo" |
| N12 | "Ana López" | Desarrollador | null (salario nulo) | Rechazado: "Salario inválido: no puede ser nulo" |

Notas sobre mensajes: los mensajes entre comillas son sugerencias de validación que facilitan pruebas y diagnósticos. Implementar mensajes consistentes ayuda a la automatización de pruebas.

---

## Cobertura y recomendaciones

- Cubrir los casos límite: salario exactamente en 15000 (aceptado), salario = 14999.99 (rechazado).
- Probar normalización de cargo (mayúsculas/minúsculas) si la interfaz permite introducir cadenas libres.
- Probar nombres con caracteres internacionales y guiones (p. ej. "María-José Pérez").
- Añadir pruebas automatizadas unitarias que verifiquen la validación del constructor/settters de `Empleado` (happy path + 6-8 tests de fallo). Recomendación: en Java usar JUnit (crear tests que lanzan excepciones o devuelven booleanos de validación).

---

Resumen de criterios de aceptación (rápido):
- Nombre: > 1 palabra y no vacío.
- Cargo: uno de los definidos por `Cargo`.
- Salario: numérico, >= 0 y >= 15.000.
