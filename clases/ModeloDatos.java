package clases;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import clasesempleado.*;

public class ModeloDatos {

    HashMap<String, Paciente> pacientesMap;
    HashMap<String, EmpleadoPlanilla> empleadosPlanillaMap;
    HashMap<String, EmpleadoEventual> empleadosEventualMap;
    HashMap<String, Medico> medicosMap;
    ArrayList<CitaMedica> citasList;

    public ModeloDatos() {
        pacientesMap = new HashMap<>();
        empleadosPlanillaMap = new HashMap<>();
        empleadosEventualMap = new HashMap<>();
        medicosMap = new HashMap<>();
        citasList = new ArrayList<>();
    }

    // =================== REGISTRO DE PERSONAS =====================
    public void registrarPersona(Paciente miPaciente) {
        if (existePersona(miPaciente.getNumeroDeDNI())) {
            System.out.println("Ya existe una persona registrada con ese documento.");
            return;
        }
        pacientesMap.put(miPaciente.getNumeroDeDNI(), miPaciente);
        System.out.println("Se ha registrado el paciente " + miPaciente.getNombre() + " satisfactoriamente.");
    }

    public void registrarPersona(EmpleadoPlanilla miEmpPlanilla) {
        if (existePersona(miEmpPlanilla.getNumeroDeDNI())) {
            System.out.println("Ya existe una persona registrada con ese documento.");
            return;
        }
        empleadosPlanillaMap.put(miEmpPlanilla.getNumeroDeDNI(), miEmpPlanilla);
        System.out.println("Se ha registrado el empleado por planilla " + miEmpPlanilla.getNombre() + " satisfactoriamente.");
    }

    public void registrarPersona(EmpleadoEventual miEmpEventual) {
        if (existePersona(miEmpEventual.getNumeroDeDNI())) {
            System.out.println("Ya existe una persona registrada con ese documento.");
            return;
        }
        empleadosEventualMap.put(miEmpEventual.getNumeroDeDNI(), miEmpEventual);
        System.out.println("Se ha registrado el empleado eventual " + miEmpEventual.getNombre() + " satisfactoriamente.");
    }

    public void registrarPersona(Medico miMedico) {
        if (existePersona(miMedico.getNumeroDeDNI())) {
            System.out.println("Ya existe una persona registrada con ese documento.");
            return;
        }
        medicosMap.put(miMedico.getNumeroDeDNI(), miMedico);
        System.out.println("Se ha registrado el médico " + miMedico.getNombre() + " satisfactoriamente.");
    }

    private boolean existePersona(String dni) {
        return pacientesMap.containsKey(dni)
                || empleadosPlanillaMap.containsKey(dni)
                || empleadosEventualMap.containsKey(dni)
                || medicosMap.containsKey(dni);
    }

    // =================== IMPRESIONES CON VALIDACIONES =====================
    public void imprimirPacientes() {
        if (pacientesMap.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }

        String msj = "PACIENTES REGISTRADOS\n";
        Iterator<String> iterador = pacientesMap.keySet().iterator();
        while (iterador.hasNext()) {
            String clave = iterador.next();
            pacientesMap.get(clave).imprimirDatosPersona(msj);
        }
    }

    public void imprimirEmpleadoEventuales() {
        if (empleadosEventualMap.isEmpty()) {
            System.out.println("No hay empleados eventuales registrados.");
            return;
        }

        String msj = "EMPLEADOS EVENTUALES REGISTRADOS\n";
        for (String clave : empleadosEventualMap.keySet()) {
            empleadosEventualMap.get(clave).imprimirDatosPersona(msj);
        }
    }

    public void imprimirEmpleadoPorPlanilla() {
        if (empleadosPlanillaMap.isEmpty() && medicosMap.isEmpty()) {
            System.out.println("No hay empleados por planilla ni médicos registrados.");
            return;
        }

        if (!empleadosPlanillaMap.isEmpty()) {
            String msj = "EMPLEADOS POR PLANILLA REGISTRADOS\n";
            for (EmpleadoPlanilla empleadoPlanilla : empleadosPlanillaMap.values()) {
                empleadoPlanilla.imprimirDatosPersona(msj);
            }
        }

        if (!medicosMap.isEmpty()) {
            String msj = "MÉDICOS REGISTRADOS (TIPO PLANILLA)\n";
            for (Medico medico : medicosMap.values()) {
                medico.imprimirDatosPersona(msj);
            }
        }
    }

    public void imprimirMedicos() {
        if (medicosMap.isEmpty()) {
            System.out.println("No hay médicos registrados.");
            return;
        }

        String msj = "MÉDICOS REGISTRADOS\n";
        for (Map.Entry<String, Medico> elemento : medicosMap.entrySet()) {
            elemento.getValue().imprimirDatosPersona(msj);
        }
    }

    // =================== CONSULTAS INDIVIDUALES =====================
    public Paciente consultarPacientePorDocumento(String documento) {
        return pacientesMap.getOrDefault(documento, null);
    }

    public EmpleadoEventual consultarEmpleadoEventualPorDocumento(String documento) {
        return empleadosEventualMap.getOrDefault(documento, null);
    }

    public EmpleadoPlanilla consultarEmpleadoPlanillaPorDocumento(String documento) {
        return empleadosPlanillaMap.getOrDefault(documento, null);
    }

    public Medico consultarMedicoPorDocumento(String documento) {
        return medicosMap.getOrDefault(documento, null);
    }

    // =================== REGISTRO DE CITAS =====================
    public void registarCitaMedica(CitaMedica miCita) {
        citasList.add(miCita);
        System.out.println("Se ha registrado la cita exitosamente\n");
        System.out.println(miCita.informacionCitaMedica());
    }
}
