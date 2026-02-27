public class Empleado {

    private String nombre;
    private String puesto;
    private Empleado[] subordinados;
    private int numSubordinados;
    private int capacidadMaxima;

    public Empleado(String nombre, String puesto, int maxSubordinados) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.capacidadMaxima = maxSubordinados;
        this.subordinados = new Empleado[maxSubordinados];
        this.numSubordinados = 0;
    }

    public boolean agregarSubordinado(Empleado empleado) {
        if (numSubordinados < capacidadMaxima) {
            subordinados[numSubordinados] = empleado;
            numSubordinados++;
            return true;
        }
        return false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public Empleado[] getSubordinados() {
        return subordinados;
    }

    public int getNumSubordinados() {
        return numSubordinados;
    }

    public String obtenerInfo() {
        return nombre + " (" + puesto + ")";
    }

    public boolean tieneSubordinados() {
        return numSubordinados > 0;
    }
}


