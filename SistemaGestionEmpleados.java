package com.example;

import java.util.Scanner;

public class SistemaGestionEmpleados {

    public static void main(String[] args) {
    Empleados empleados = new Empleados(Constantes.INICIAL_CAPACIDAD_EMPLEADOS);
    empleados.darAlta(new Empleado("Juan", Cargo.DESARROLLADOR, 50000));
    empleados.darAlta(new Empleado("María", Cargo.DISEÑADORA, 45000));
    empleados.darAlta(new Empleado("Pedro", Cargo.GERENTE, 60000));

    java.util.Scanner scanner = new Scanner(System.in);
    System.out.print(Constantes.PROMPT_PORCENTAJE);
        double porcentaje = scanner.nextDouble();

        empleados.aumentarSalario(porcentaje);

    System.out.println(Constantes.TITULO_LISTA_EMPLEADOS);
        empleados.mostrarListado();

        scanner.close();
    }
}