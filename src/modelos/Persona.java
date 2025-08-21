package modelos;

public class Persona {

    private final String apellido1; // requerido
    private final String apellido2; // requerido
    private final String nombres; // requerido
    private final String identificacion; // requerido

    private final int edad; // opcional
    private final String direccion; // opcional
    private final String telefono; // opcional
    private final String email; // opcional
    private final boolean ingles; // opcional

    public Persona(PersonaBuilder builder) {
        this.apellido1 = builder.apellido1;
        this.apellido2 = builder.apellido2;
        this.nombres = builder.nombres;
        this.identificacion = builder.identificacion;
        this.edad = builder.edad;
        this.direccion = builder.direccion;
        this.telefono = builder.telefono;
        this.email = builder.email;
        this.ingles = builder.ingles;
    }

    public String getApellido1() {
        return apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public String getNombres() {
        return nombres;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    public boolean hablaIngles() {
        return ingles;
    }

    private String getDato(String dato) {
        return dato != null ? dato : "sin dato";
    }

    @Override
    public String toString() {
        return "Persona: " + this.apellido1 + " " +
                this.apellido2 + " " +
                this.nombres + ", " +
                this.identificacion + ", " +
                (this.edad > 0 ? this.edad + " años," : "sin edad,") +
                getDato(this.direccion) +","+
                getDato(this.telefono) +","+
                getDato(this.email) +","+
                (this.hablaIngles() ? "habla ingles" : "no habla inglés");
    }

    public static class PersonaBuilder {
        private final String apellido1; // requerido
        private final String apellido2; // requerido
        private final String nombres; // requerido
        private final String identificacion; // requerido

        private int edad; // opcional
        private String direccion; // opcional
        private String telefono; // opcional
        private String email; // opcional
        private boolean ingles; // opcional

        public PersonaBuilder(String apellido1, String apellido2, String nombres, String identificacion) {
            this.apellido1 = apellido1;
            this.apellido2 = apellido2;
            this.nombres = nombres;
            this.identificacion = identificacion;
        }

        public PersonaBuilder edad(int edad) {
            this.edad = edad;
            return this;
        }

        public PersonaBuilder direccion(String direccion) {
            this.direccion = direccion;
            return this;
        }

        public PersonaBuilder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public PersonaBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PersonaBuilder ingles(boolean ingles) {
            this.ingles = ingles;
            return this;
        }

        public Persona build() {
            return new Persona(this);
        }

    }

}
