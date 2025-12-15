package clasesempleado;

import clases.Persona;
import javax.swing.JOptionPane;

public class Empleado extends Persona {

    private String codigoDeEmpleado;
    private int numeroDeHorasExtras;
    private String fechaDeIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        codigoDeEmpleado = JOptionPane.showInputDialog("Ingrese su código de empleado");

        try {
            numeroDeHorasExtras = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de horas extras trabajadas"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido. Se asignará 0 horas extra.");
            numeroDeHorasExtras = 0;
        }

        fechaDeIngreso = JOptionPane.showInputDialog("Ingrese la fecha de ingreso (dd/mm/aaaa)");
        area = JOptionPane.showInputDialog("Ingrese el área en la que trabaja");
        cargo = JOptionPane.showInputDialog("Ingrese su cargo");
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos += "Código De Empleado: " + codigoDeEmpleado + "\n";
        datos += "Número De Horas Extras: " + numeroDeHorasExtras + "\n";
        datos += "Fecha De Ingreso: " + fechaDeIngreso + "\n";
        datos += "Área: " + area + "\n";
        datos += "Cargo: " + cargo + "\n";

        System.out.println(datos);
    }

    public String getCodigoDeEmpleado() {
        return codigoDeEmpleado;
    }

    public void setCodigoDeEmpleado(String codigoDeEmpleado) {
        this.codigoDeEmpleado = codigoDeEmpleado;
    }

    public int getNumeroDeHorasExtras() {
        return numeroDeHorasExtras;
    }

    public void setNumeroDeHorasExtras(int numeroDeHorasExtras) {
        this.numeroDeHorasExtras = numeroDeHorasExtras;
    }

    public String getFechaDeIngreso() {
        return fechaDeIngreso;
    }

    public void setFechaDeIngreso(String fechaDeIngreso) {
        this.fechaDeIngreso = fechaDeIngreso;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}
