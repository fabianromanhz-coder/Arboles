import javax.sound.midi.Soundbank;

public class Empresa {
    public static void main(String[] args) {
        Organizacion empresa = new Organizacion();

        empresa.setBoss("Laura Martínez", "BOSS", 3);

        empresa.agregarEmpleado("Laura Martínez", "Carlos López", "Director de Ventas", 2);
        empresa.agregarEmpleado("Laura Martínez", "Ana García", "Directora de Tecnología", 3);
        empresa.agregarEmpleado("Laura Martínez", "Miguel Rodríguez", "Director de Operaciones", 2);

        empresa.agregarEmpleado("Carlos López", "Pedro Sánchez", "Gerente de Ventas Norte", 2);
        empresa.agregarEmpleado("Carlos López", "Sofía Pérez", "Gerente de Ventas Sur", 2);

        empresa.agregarEmpleado("Ana García", "Luis Fernández", "Gerente de Desarrollo", 2);
        empresa.agregarEmpleado("Ana García", "Elena Gómez", "Gerente de Infraestructura", 2);
        empresa.agregarEmpleado("Ana García", "David Ruiz", "Gerente de QA", 1);

        empresa.agregarEmpleado("Miguel Rodríguez", "Diego Torres", "Gerente de Logística", 2);
        empresa.agregarEmpleado("Miguel Rodríguez", "Carmen Díaz", "Gerente de Producción", 2);

        empresa.agregarEmpleado("Pedro Sánchez", "Juan Castro", "Vendedor", 0);
        empresa.agregarEmpleado("Pedro Sánchez", "María López", "Vendedora", 0);

        empresa.agregarEmpleado("Luis Fernández", "Roberto Vega", "Programador Senior", 0);
        empresa.agregarEmpleado("Luis Fernández", "Patricia Mora", "Programadora", 0);

        empresa.agregarEmpleado("Diego Torres", "Javier Ruiz", "Analista de Logística", 0);
        empresa.agregarEmpleado("Diego Torres", "Lucía Herrera", "Asistente de Logística", 0);



        //Sacar el árbol entero
        System.out.println("Mostrar todas las personas de la empresa");
        empresa.mostrarOrganigrama();
        System.out.println();


        System.out.println("Recorrido");
        empresa.recorridoBFS();
        System.out.println();


        System.out.println("Buscando personas en la empresa");
        empresa.buscarYMostrar("Ana García");
        empresa.buscarYMostrar("Juan Castro");
        empresa.buscarYMostrar("Roberto Vega");
    }
}



