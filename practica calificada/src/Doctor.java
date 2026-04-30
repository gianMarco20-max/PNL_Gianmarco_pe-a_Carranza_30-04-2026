public class Doctor extends Persona {
    private String especialidad;
    private String numeroDeLicencia;
    private Paciente[] pacientes;
    private int cantidadPacientes;

    public Doctor(String nombre, int edad, String genero, String identificacion,
                  String especialidad, String numeroDeLicencia) {
        super(nombre, edad, genero, identificacion);
        this.especialidad = especialidad;
        this.numeroDeLicencia = numeroDeLicencia;
        this.pacientes = new Paciente[10];
        this.cantidadPacientes = 0;
    }

    public void agregarPaciente(Paciente paciente) {
        if (cantidadPacientes < pacientes.length) {
            pacientes[cantidadPacientes] = paciente;
            cantidadPacientes++;
        } else {
            System.out.println("Ya no se pueden agregar mas pacientes.");
        }
    }

    public void mostrarPacientes() {
        System.out.println("Pacientes del doctor " + nombre + ":");

        if (cantidadPacientes == 0) {
            System.out.println("No tiene pacientes asignados.");
        } else {
            for (int i = 0; i < cantidadPacientes; i++) {
                System.out.println("- " + pacientes[i].getNombre());
            }
        }
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getNumeroDeLicencia() {
        return numeroDeLicencia;
    }
}
