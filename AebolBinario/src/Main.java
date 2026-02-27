public class Main {
    public static void main(String[] args) {

        ArbolGenealogico familia = new ArbolGenealogico();

        familia.insertarPersona(null, "José Pérez", 75);
        familia.insertarPersona("José Pérez", "María Pérez", 70);

        familia.insertarPersona("José Pérez", "Ana Pérez", 45);
        familia.insertarPersona("José Pérez", "Carlos Pérez", 42);
        familia.insertarPersona("José Pérez", "Luisa Pérez", 40);

        familia.insertarPersona("Ana Pérez", "Pedro Pérez", 20);
        familia.insertarPersona("Ana Pérez", "Sofía Pérez", 18);

        familia.insertarPersona("Carlos Pérez", "Diego Pérez", 15);
        familia.insertarPersona("Carlos Pérez", "Valentina Pérez", 12);

        familia.insertarPersona("Luisa Pérez", "Martín Pérez", 10);

        familia.insertarPersona("Pedro Pérez", "Lucas Pérez", 3);
        familia.insertarPersona("Pedro Pérez", "Camila Pérez", 1);


        System.out.println("Mostrar a todas las personas");
        familia.mostrarArbol();
        System.out.println();


        System.out.println("Recorrido");
        familia.recorridoPre();
        System.out.println();


        System.out.println("Buscando personas en el árbol familiar");

        //Casos de prueba, el ultimo no existe
        familia.buscarYMostrar("Ana Pérez");
        familia.buscarYMostrar("Lucas Pérez");
        familia.buscarYMostrar("Roberto Pérez");
    }
}


