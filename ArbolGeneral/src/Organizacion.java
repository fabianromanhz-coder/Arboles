public class Organizacion {

    private Empleado boss;

    public void setBoss(String nombre, String puesto, int maxSubordinados) {
        boss = new Empleado(nombre, puesto, maxSubordinados);
    }

    public boolean agregarEmpleado(String nombreJefe, String nombreEmpleado, String puesto, int maxSubordinados) {
        if (boss == null) {
            System.out.println("Primero va el jefe absoluto");
            return false;
        }

        Empleado jefe = buscarEmpleado(boss, nombreJefe);

        if (jefe == null) {
            System.out.println("No se encontró a: " + nombreJefe);
            return false;
        }

        Empleado nuevo = new Empleado(nombreEmpleado, puesto, maxSubordinados);

        return jefe.agregarSubordinado(nuevo);
    }

    private Empleado buscarEmpleado(Empleado actual, String nombre) {
        if (actual == null) {
            return null;
        }

        if (actual.getNombre().equals(nombre)) {
            return actual;
        }

        for (int i = 0; i < actual.getNumSubordinados(); i++) {
            Empleado encontrado = buscarEmpleado(actual.getSubordinados()[i], nombre);
            if (encontrado != null) {
                return encontrado;
            }
        }

        return null;
    }

    public void recorridoBFS() {

        if (boss == null) {
            System.out.println("La empresa no tiene empleados");
            return;
        }

        LinkedQueue<Empleado> cola = new LinkedQueue<>();

        cola.add(boss);

        int nivel = 0;
        while (!cola.isEmpty()) {

            int empleadosEnNivel = cola.size();

            for (int i = 0; i < empleadosEnNivel; i++) {

                Empleado actual = cola.poll();
                System.out.println("  - " + actual.obtenerInfo());

                for (int j = 0; j < actual.getNumSubordinados(); j++) {
                    cola.add(actual.getSubordinados()[j]);
                }
            }

            nivel++;
        }
    }

    public void mostrarOrganigrama() {
        mostrarRecursivo(boss, 0);
    }

    private void mostrarRecursivo(Empleado emp, int nivel) {
        if (emp != null) {

            for (int i = 0; i < nivel; i++) {
                System.out.print("  ");
            }
            System.out.println(emp.obtenerInfo());

            for (int i = 0; i < emp.getNumSubordinados(); i++) {
                mostrarRecursivo(emp.getSubordinados()[i], nivel + 1);
            }
        }
    }

    public void buscarYMostrar(String nombre) {
        Empleado encontrado = buscarEmpleado(boss, nombre);

        if (encontrado != null) {
            System.out.println("EMPLEADO ENCONTRADO:");
            System.out.println("Nombre: " + encontrado.getNombre());
            System.out.println("Puesto: " + encontrado.getPuesto());

            if (encontrado.tieneSubordinados()) {
                System.out.println("Subordinados:");
                for (int i = 0; i < encontrado.getNumSubordinados(); i++) {
                    System.out.println(" - " + encontrado.getSubordinados()[i].obtenerInfo());
                }
            } else {
                System.out.println("No tiene subordinados");
            }
        } else {
            System.out.println("No se encontró a " + nombre + " en la empresa");
        }
    }
}




