public class Persona {

    private String nombre;
    private int edad;
    private Persona hijoIzquierdo;
    private Persona hijoDerecho;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.hijoIzquierdo = null;
        this.hijoDerecho = null;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public Persona getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public void setHijoIzquierdo(Persona hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public Persona getHijoDerecho() {
        return hijoDerecho;
    }

    public void setHijoDerecho(Persona hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    public boolean tieneHijos() {
        return hijoIzquierdo != null || hijoDerecho != null;
    }

    public String obtenerInformacion() {
        return nombre + " (" + edad + " años)";
    }
}



