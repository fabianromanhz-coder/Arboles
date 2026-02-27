public class ArbolGenealogico {

    private Persona raiz;

    public ArbolGenealogico() {
        this.raiz = null;
    }

    public boolean insertarPersona(String nombrePadre, String nombreHijo, int edadHijo) {

        if (raiz == null) {
            raiz = new Persona(nombreHijo, edadHijo);
            return true;
        }

        Persona padre = buscarPersona(raiz, nombrePadre);

        if (padre == null) {
            System.out.println("No se encontró a " + nombrePadre);
            return false;
        }

        if (padre.getHijoIzquierdo() != null && padre.getHijoDerecho() != null) {
            System.out.println(nombrePadre + " ya tiene dos hijos");
            return false;
        }

        Persona nuevoHijo = new Persona(nombreHijo, edadHijo);

        if (padre.getHijoIzquierdo() == null) {
            padre.setHijoIzquierdo(nuevoHijo);
        } else {
            padre.setHijoDerecho(nuevoHijo);
        }

        return true;
    }

    private Persona buscarPersona(Persona actual, String nombreBuscado) {
        if (actual == null) {
            return null;
        }

        if (actual.getNombre().equals(nombreBuscado)) {
            return actual;
        }

        Persona encontrado = buscarPersona(actual.getHijoIzquierdo(), nombreBuscado);
        if (encontrado != null) {
            return encontrado;
        }

        return buscarPersona(actual.getHijoDerecho(), nombreBuscado);
    }

    public void recorridoPre() {

        if (raiz == null) {
            System.out.println("El árbol está vacío");
            return;
        }

        Interfaz<Persona> pila = new LinkedStak<>();

        pila.Push(raiz);

        while (!pila.isEmpty()) {
            Persona actual = pila.Pop();

            if (actual.getHijoDerecho() != null) {
                pila.Push(actual.getHijoDerecho());
            }

            if (actual.getHijoIzquierdo() != null) {
                pila.Push(actual.getHijoIzquierdo());
            }
        }
    }

    public void mostrarArbol() {
        mostrarRecursivo(raiz, 0);
    }

    private void mostrarRecursivo(Persona persona, int nivel) {
        if (persona != null) {
            for (int i = 0; i < nivel; i++) {
                System.out.print("  ");
            }
            System.out.println(persona.obtenerInformacion());

            mostrarRecursivo(persona.getHijoIzquierdo(), nivel + 1);
            mostrarRecursivo(persona.getHijoDerecho(), nivel + 1);
        }
    }

    public void buscarYMostrar(String nombre) {
        Persona encontrada = buscarPersona(raiz, nombre);

        if (encontrada != null) {
            System.out.println("PERSONA ENCONTRADA:");
            System.out.println("Nombre: " + encontrada.getNombre());
            System.out.println("Edad: " + encontrada.getEdad());

            if (encontrada.tieneHijos()) {
                System.out.println("\tHijos:");
                if (encontrada.getHijoIzquierdo() != null) {
                    System.out.println(encontrada.getHijoIzquierdo().obtenerInformacion());
                }
                if (encontrada.getHijoDerecho() != null) {
                    System.out.println(encontrada.getHijoDerecho().obtenerInformacion());
                }
            } else {
                System.out.println("No tiene hijos");
            }
        } else {
            System.out.println("No se encontró a " + nombre);
        }
    }
}


