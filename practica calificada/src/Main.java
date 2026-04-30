public class Main {
    public static void main(String[] args) {
        // Creamos un paciente
        Paciente paciente1 = new Paciente("Ana Torres", 25, "Femenino", "P001");
        paciente1.agregarHistorial("Dolor de cabeza", "Presenta dolor desde hace 2 dias");

        // Creamos un doctor
        Doctor doctor1 = new Doctor("Luis Ramos", 40, "Masculino", "D001",
                "Medicina general", "LIC123");

        // Agregamos el paciente al arreglo de pacientes del doctor
        doctor1.agregarPaciente(paciente1);

        // La cita une al paciente con el doctor
        Cita cita1 = new Cita(paciente1, doctor1, "30/04/2026", "08:00",
                "Consulta medica");

        System.out.println("=== SISTEMA DE CLINICA ===");
        System.out.println("Paciente: " + paciente1.getNombre());
        System.out.println("Doctor: " + doctor1.getNombre());
        System.out.println();

        System.out.println("Cita registrada:");
        cita1.detallesCita();
    }
}
