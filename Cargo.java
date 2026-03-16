
public enum Cargo {
    DESARROLLADOR("Desarrollador"),
    DISEÑADORA("Diseñadora"),
    GERENTE("Gerente");

    private final String nombre;

    Cargo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public static Cargo fromNombre(String nombre) {
        if (nombre == null) return null;
        for (Cargo c : values()) {
            if (c.nombre.equalsIgnoreCase(nombre)) {
                return c;
            }
        }
    throw new IllegalArgumentException(Constantes.CARGO_INVALIDO_PREFIX + nombre);
    }

    public static String listaPosibles() {
        StringBuilder sb = new StringBuilder();
        for (Cargo c : values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(c.getNombre());
        }
        return sb.toString();
    }
}
