import modelos.Persona;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("\n\n");

        Persona persona1 = new Persona.PersonaBuilder("ACOSTA", "PULGAR", "YAEL PAOLA", "1020999777")
                .build();

        Persona persona2 = new Persona.PersonaBuilder("VERGARA", "VASQUEZ", "LINDA MARIA", "1155888666")
                .edad(20)
                .build();

                Persona persona3 = new Persona.PersonaBuilder("MUÑOZ", "CADAVID", "JOSE DAVID", "1020333444")
                .edad(26)
                .telefono("3214555888")
                .build();


        System.out.println(persona1.toString());
        System.out.println(persona2.toString());
        System.out.println(persona3.toString());
    }
}
