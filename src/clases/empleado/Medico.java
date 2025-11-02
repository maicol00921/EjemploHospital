package clases.empleado;
import javax.swing.JOptionPane;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private int numeroDeConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        especialidad = JOptionPane.showInputDialog("Ingrese la especialidad");
        try {
            numeroDeConsultorio = Integer.parseInt(JOptionPane.showInputDialog("Num consultorio"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido de consultorio.");
            numeroDeConsultorio = 0;
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos = "Especialidad: " + especialidad + "\n";
        datos += "Numero de Consultorio: " + numeroDeConsultorio + "\n";
        System.out.print(datos);
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    public int getNumeroDeConsultorio() {
        return numeroDeConsultorio;
    }
    public void setNumeroDeConsultorio(int numeroDeConsultorio) {
        this.numeroDeConsultorio = numeroDeConsultorio;
    }
}