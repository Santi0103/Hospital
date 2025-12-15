import javax.swing.JOptionPane;
import clasesempleado.*;
import clases.*;

public class Procesos {

    ModeloDatos miModeloDatos = new ModeloDatos();

    public Procesos() {
        mostrarMenu();
    }

    private void mostrarMenu() {
        String menu = "HOSPITAL - MENÚ PRINCIPAL\n\n";
        menu += "1. Registrar Paciente\n";
        menu += "2. Registrar Empleado Eventual\n";
        menu += "3. Registrar Empleado Por Planilla\n";
        menu += "4. Registrar Médico\n";
        menu += "5. Imprimir Pacientes\n";
        menu += "6. Imprimir Empleados Eventuales\n";
        menu += "7. Imprimir Empleados Por Planilla (y Médicos)\n";
        menu += "8. Imprimir Médicos\n";
        menu += "9. Consultar Persona Por Documento\n";
        menu += "10. Salir\n";

        int opcion = 0;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
                ejecutarMenu(opcion);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número válido.");
            }
        } while (opcion != 10);
    }

    private void ejecutarMenu(int opcion) {
        switch (opcion) {
            case 1:
                Paciente miPaciente = new Paciente();
                miPaciente.registrarDatos();
                miModeloDatos.registrarPersona(miPaciente);
                break;

            case 2:
                EmpleadoEventual miEmpEventual = new EmpleadoEventual();
                miEmpEventual.registrarDatos();
                miModeloDatos.registrarPersona(miEmpEventual);
                break;

            case 3:
                EmpleadoPlanilla miEmpPlanilla = new EmpleadoPlanilla();
                miEmpPlanilla.registrarDatos();
                miModeloDatos.registrarPersona(miEmpPlanilla);
                break;

            case 4:
                Medico miMedico = new Medico();
                miMedico.registrarDatos();
                miModeloDatos.registrarPersona(miMedico);
                break;

            case 5:
                miModeloDatos.imprimirPacientes();
                break;

            case 6:
                miModeloDatos.imprimirEmpleadoEventuales();
                break;

            case 7:
                miModeloDatos.imprimirEmpleadoPorPlanilla();
                break;

            case 8:
                miModeloDatos.imprimirMedicos();
                break;

            case 9:
                consultarPorDocumento();
                break;

            case 10:
                JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                break;

            default:
                JOptionPane.showMessageDialog(null, "Opción no válida, intente nuevamente.");
        }
    }

    private void consultarPorDocumento() {
        String documento = JOptionPane.showInputDialog("Ingrese el número de documento a consultar");

        Persona persona = miModeloDatos.consultarPacientePorDocumento(documento);
        if (persona != null) {
            persona.imprimirDatosPersona("PACIENTE ENCONTRADO\n");
            return;
        }

        EmpleadoEventual empEventual = miModeloDatos.consultarEmpleadoEventualPorDocumento(documento);
        if (empEventual != null) {
            empEventual.imprimirDatosPersona("EMPLEADO EVENTUAL ENCONTRADO\n");
            return;
        }

        EmpleadoPlanilla empPlanilla = miModeloDatos.consultarEmpleadoPlanillaPorDocumento(documento);
        if (empPlanilla != null) {
            empPlanilla.imprimirDatosPersona("EMPLEADO POR PLANILLA ENCONTRADO\n");
            return;
        }

        Medico medico = miModeloDatos.consultarMedicoPorDocumento(documento);
        if (medico != null) {
            medico.imprimirDatosPersona("MÉDICO ENCONTRADO\n");
            return;
        }

        JOptionPane.showMessageDialog(null, "No se encontró ninguna persona con ese documento.");
    }
}
