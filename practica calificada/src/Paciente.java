public class Paciente extends Persona {
    private String motivoHistorial;
    private String detallesHistorial;

    public Paciente(String nombre, int edad, String genero, String identificacion) {
        super(nombre, edad, genero, identificacion);
        this.motivoHistorial = "";
        this.detallesHistorial = "";

    }

    public void agregarHistorial(String motivo, String detalles) {
        motivoHistorial = motivo;
        detallesHistorial = detalles;
    }

    public void mostrarHistorial() {
        System.out.println("Historial medico de " + nombre + ":");

        if (motivoHistorial.equals("")) {
            System.out.println("No tiene historial registrado.");
        } else {
            System.out.println(motivoHistorial + ": " + detallesHistorial);
        }
    }
}
