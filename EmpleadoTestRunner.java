package com.example;

public class EmpleadoTestRunner {
    public static void main(String[] args) {
        int passed = 0, failed = 0;
        try { testV1(); passed++; } catch (Throwable t) { failed++; System.out.println("V1 FAILED: " + t.getMessage()); }
        try { testV2(); passed++; } catch (Throwable t) { failed++; System.out.println("V2 FAILED: " + t.getMessage()); }
        try { testV3(); passed++; } catch (Throwable t) { failed++; System.out.println("V3 FAILED: " + t.getMessage()); }
        try { testV4(); passed++; } catch (Throwable t) { failed++; System.out.println("V4 FAILED: " + t.getMessage()); }
        try { testV5(); passed++; } catch (Throwable t) { failed++; System.out.println("V5 FAILED: " + t.getMessage()); }

        try { testN1(); passed++; } catch (Throwable t) { failed++; System.out.println("N1 FAILED (expected exception): " + t.getMessage()); }
        try { testN2(); passed++; } catch (Throwable t) { failed++; System.out.println("N2 FAILED (expected exception): " + t.getMessage()); }
        try { testN3(); passed++; } catch (Throwable t) { failed++; System.out.println("N3 FAILED (expected exception): " + t.getMessage()); }
        try { testN4(); passed++; } catch (Throwable t) { failed++; System.out.println("N4 FAILED (expected exception): " + t.getMessage()); }
        try { testN8(); passed++; } catch (Throwable t) { failed++; System.out.println("N8 FAILED (expected exception): " + t.getMessage()); }
        try { testN9(); passed++; } catch (Throwable t) { failed++; System.out.println("N9 FAILED (expected exception): " + t.getMessage()); }
        try { testN10(); passed++; } catch (Throwable t) { failed++; System.out.println("N10 FAILED (expected exception): " + t.getMessage()); }
        try { testN11(); passed++; } catch (Throwable t) { failed++; System.out.println("N11 FAILED (expected exception): " + t.getMessage()); }

        System.out.println("\nRESULT: passed=" + passed + " failed=" + failed);
    }

    // Valid tests
    static void testV1() {
        Empleado e = new Empleado("Ana María", Cargo.DESARROLLADOR, 50000.00);
        if (!e.getNombre().equals("Ana María")) throw new AssertionError("Nombre distinto");
    }
    static void testV2() {
        Empleado e = new Empleado("María López", Cargo.DISEÑADORA, Constantes.SALARIO_MINIMO_CONVENIO);
        if (e.getSalario() != Constantes.SALARIO_MINIMO_CONVENIO) throw new AssertionError("Salario no igual al convenio");
    }
    static void testV3() {
        Empleado e = new Empleado("Pedro Gómez", Cargo.GERENTE, 60000);
        if (e.getCargo() != Cargo.GERENTE) throw new AssertionError("Cargo distinto");
    }
    static void testV4() {
        Empleado e = new Empleado(" Ana María López ", Cargo.DESARROLLADOR, 20000);
        if (!e.getNombre().trim().equals("Ana María López")) throw new AssertionError("Trim fallo");
    }
    static void testV5() {
        Empleado e = new Empleado("José Luís", Cargo.GERENTE, 15000.0);
        if (e.getSalario() != 15000.0) throw new AssertionError("Salario decimal fallo");
    }

    // Invalid tests (should throw IllegalArgumentException). Each test will pass if exception is thrown.
    static void testN1() {
        try {
            new Empleado("", Cargo.DESARROLLADOR, 30000);
            throw new AssertionError("Expected IllegalArgumentException for empty name");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN2() {
        try {
            new Empleado("Juan", Cargo.DESARROLLADOR, 30000);
            throw new AssertionError("Expected IllegalArgumentException for single-word name");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN3() {
        try {
            new Empleado("   ", Cargo.DISEÑADORA, 20000);
            throw new AssertionError("Expected IllegalArgumentException for spaces name");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN4() {
        try {
            new Empleado("Ana López", null, 40000);
            throw new AssertionError("Expected IllegalArgumentException for null cargo");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN8() {
        try {
            new Empleado("María López", Cargo.DISEÑADORA, -1000);
            throw new AssertionError("Expected IllegalArgumentException for negative salary");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN9() {
        try {
            new Empleado("Luis Fernández", Cargo.DESARROLLADOR, 10000);
            throw new AssertionError("Expected IllegalArgumentException for salary below convenio");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN10() {
        try {
            new Empleado(null, Cargo.DESARROLLADOR, 25000);
            throw new AssertionError("Expected IllegalArgumentException for null name");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
    static void testN11() {
        try {
            new Empleado("Ana López", null, 25000);
            throw new AssertionError("Expected IllegalArgumentException for null cargo");
        } catch (IllegalArgumentException ex) {
            // expected
        }
    }
}
