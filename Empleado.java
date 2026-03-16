package com.example;

class Empleado {
    private String nombre;
    private Cargo cargo;
    private double salario;

    public Empleado(String nombre, Cargo cargo, double salario) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    validar();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    validarNombre();
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    validarCargo();
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
        validarSalario();
    }

    private void validar() {
        validarNombre();
        validarCargo();
        validarSalario();
    }

    private void validarNombre() {
        if (nombre == null) {
            throw new IllegalArgumentException("Nombre inválido: no puede ser nulo");
        }
        String t = nombre.trim();
        if (t.isEmpty()) {
            throw new IllegalArgumentException("Nombre inválido: no puede estar vacío");
        }
        String[] parts = t.split("\\s+");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Nombre inválido: debe contener al menos dos palabras");
        }
    }

    private void validarCargo() {
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo inválido: no puede ser nulo");
        }
        // cargo es enum; si se necesita comprobación adicional se hace en other logic
    }

    private void validarSalario() {
        // En Java primitivo double nunca es null; asumimos que se usa primitivo en la API.
        if (salario < 0) {
            throw new IllegalArgumentException("Salario inválido: no puede ser negativo");
        }
        if (salario < Constantes.SALARIO_MINIMO_CONVENIO) {
            throw new IllegalArgumentException("Salario inválido: por debajo del convenio mínimo (>= " + Constantes.SALARIO_MINIMO_CONVENIO + ")");
        }
    }

    @Override
    public String toString() {
    return Constantes.EMPLEADO_PREFIX +
        Constantes.EMPLEADO_NOMBRE_LABEL + nombre + "'" +
        Constantes.EMPLEADO_CARGO_LABEL + (cargo != null ? cargo.getNombre() : "") + "'" +
        Constantes.EMPLEADO_SALARIO_LABEL + salario +
        Constantes.EMPLEADO_SUFFIX;
    }
}