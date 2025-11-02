package clases.empleado;
import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            honorariosPorHora = Double.parseDouble(JOptionPane.showInputDialog("Ingrese los honorarios por hora"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un número numero valido para los honorarios.");
            honorariosPorHora = 0.0;
        }
        fechaTerminoContrato = JOptionPane.showInputDialog("Ingrese la fecha de finalizacion del contrato (dd/mm/aaaa)");
    }
    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos = "Honorarios por Hora: " + honorariosPorHora + "\n";
        datos += "Fecha Termino Contrato: " + fechaTerminoContrato + "\n";
        System.out.print(datos);
    }

    public double getHonorariosPorHora() {
        return honorariosPorHora;
    }
    public void setHonorariosPorHora(double honorariosPorHora) {
        this.honorariosPorHora = honorariosPorHora;
    }
    public String getFechaTerminoContrato() {
        return fechaTerminoContrato;
    }
    public void setFechaTerminoContrato(String fechaTerminoContrato) {
        this.fechaTerminoContrato = fechaTerminoContrato;
    }
}