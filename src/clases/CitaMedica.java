package clases;
import clases.empleado.*;

public class CitaMedica {
    private String paciente;
    private String medico;
    private String fechaCita;
    private String horaCita;
    private String motivo;
    private Paciente objPaciente;
    private Medico objMedico;

    public CitaMedica(String paciente, String medico, String fechaCita, String horaCita, String motivo, Paciente objPaciente, Medico objMedico) {
        this.paciente = paciente;
        this.medico = medico;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.motivo = motivo;
        this.objPaciente = objPaciente;
        this.objMedico = objMedico;
    }

    public void imprimirInformacionCitaMedica() {
        String datosCita = "";
        datosCita += "Paciente: " + paciente + "\n";
        datosCita += "Historia Clinica: " + objPaciente.getNumeroDeHistoriaClinica() + "\n";
        datosCita += "Medico: " + medico + "\n";
        datosCita += "Numero de Consultorio: " + objMedico.getNumeroDeConsultorio() + "\n";
        datosCita += "Fecha Cita: " + fechaCita + "\n";
        datosCita += "Hora Cita: " + horaCita + "\n";
        datosCita += "Motivo: " + motivo + "\n";
        System.out.println(datosCita);
    }
}
