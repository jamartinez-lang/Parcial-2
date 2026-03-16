package com.example;

public class Empleados {
    public Empleado[] lista;

    public Empleados(int capacidad) {
        this.lista = new Empleado[capacidad];
    }

    public void darAlta(Empleado empleado) {
        for (int i = 0; i < lista.length; i++) {
            if (lista[i] == null) {
                lista[i] = empleado;
                return;
            }
        }
        // Si no hay hueco, ampliamos el array (estrategia simple)
    Empleado[] nueva = new Empleado[lista.length + Constantes.CRECIMIENTO_ARRAY];
        System.arraycopy(lista, 0, nueva, 0, lista.length);
        nueva[lista.length] = empleado;
        lista = nueva;
    }

    public void aumentarSalario(double porcentaje) {
        for (Empleado empleado : lista) {
            if (empleado != null) {
                double nuevoSalario = empleado.getSalario() * (1 + porcentaje / 100);
                empleado.setSalario(nuevoSalario);
            }
        }
    }

    public void mostrarListado() {
        for (Empleado empleado : lista) {
            if (empleado != null) {
                System.out.println(empleado);
            }
        }
    }
}
