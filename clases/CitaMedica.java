package clases;

import clasesempleado.Medico;

public class CitaMedica {
    
    private Paciente paciente;
    private Medico medico;
    private String servicios;
    private String fechaConsulta;
    private String horaConsulta;
    private String lugar;

    public CitaMedica(Paciente paciente, Medico medico, String servicios, String fechaConsulta, String horaConsulta, String lugar) {
        this.paciente = paciente;
        this.medico = medico;
        this.servicios = servicios;
        this.fechaConsulta = fechaConsulta;
        this.horaConsulta = horaConsulta;
        this.lugar = lugar;
    }

    public String informacionCitaMedica() {

        String datosCita="<< INFORMACIÓN CITA MEDICA >>\n";
        datosCita += "Paciente: " + paciente.getNombre() + "\n";
        datosCita += "Medico: " + medico.getNombre() + "\n";
        datosCita += "Motivo Consulta: " + servicios + "\n";
        datosCita += "Fecha Consulta: " + fechaConsulta + " - Hora: " + horaConsulta + "\n";
        datosCita += "Lugar: " + lugar + "\n\n";

        return datosCita;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(String fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }

    public String getHoraConsulta() {
        return horaConsulta;
    }

    public void setHoraConsulta(String horaConsulta) {
        this.horaConsulta = horaConsulta;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }
}
