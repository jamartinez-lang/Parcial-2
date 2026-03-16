package com.example;

public final class Constantes {
    private Constantes() {}

    // Mensajes de UI
    public static final String PROMPT_PORCENTAJE = "Introduzca el porcentaje de aumento de salario: ";
    public static final String TITULO_LISTA_EMPLEADOS = "Lista de Empleados:";

    // Texto del toString de Empleado
    public static final String EMPLEADO_PREFIX = "Empleado{";
    public static final String EMPLEADO_NOMBRE_LABEL = "nombre='";
    public static final String EMPLEADO_CARGO_LABEL = "', cargo='";
    public static final String EMPLEADO_SALARIO_LABEL = "', salario=";
    public static final String EMPLEADO_SUFFIX = "}";

    // Mensajes de error
    public static final String CARGO_INVALIDO_PREFIX = "Cargo no válido: ";

    // Números mágicos
    public static final int INICIAL_CAPACIDAD_EMPLEADOS = 3;
    public static final int CRECIMIENTO_ARRAY = 1;
    // Convenio salarial mínimo (para validaciones)
    public static final double SALARIO_MINIMO_CONVENIO = 15000.0;
}
