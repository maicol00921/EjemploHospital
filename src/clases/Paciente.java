package clases;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {
    private int numeroDeHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> listaMedicamentosAlergico;

    public Paciente() {
        listaMedicamentosAlergico = new ArrayList<String>();
    }

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        try {
            numeroDeHistoriaClinica = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de la historia clinica"));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido para la historia clínica.");
            numeroDeHistoriaClinica = 0;
        }
        sexo = JOptionPane.showInputDialog("Ingrese el sexo");
        grupoSanguineo = JOptionPane.showInputDialog("Ingrese el grupo sanguineo");
        String pregunta = JOptionPane.showInputDialog("¿Es alergico a algun medicamento? (Si/No)");
        if (pregunta.equalsIgnoreCase("Si")) {
            String medicamento;
            do {
                medicamento = JOptionPane.showInputDialog("Ingrese el nombre del medicamento al que es alergico");
                if (!medicamento.isEmpty()) {
                listaMedicamentosAlergico.add(medicamento);
                }
                pregunta = JOptionPane.showInputDialog("¿Desea ingresar otro medicamento? (Si/No)");
            } while (pregunta.equalsIgnoreCase("Si"));
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos = "Numero de Historia Clinica: " + numeroDeHistoriaClinica + "\n";
        datos += "Sexo: " + sexo + "\n";
        datos += "Grupo Sanguineo: " + grupoSanguineo + "\n";
        if (listaMedicamentosAlergico.size() > 0) {
            datos += "Lista de Medicamentos a los que es alergico:\n";
            for (String medicamento : listaMedicamentosAlergico) {
                datos += "\t" + medicamento + "\n";
            }
        }
        System.out.print(datos);
    }
    public int getNumeroDeHistoriaClinica() {
        return numeroDeHistoriaClinica;
    }
    public void setNumeroDeHistoriaClinica(int numeroDeHistoriaClinica) {
        this.numeroDeHistoriaClinica = numeroDeHistoriaClinica;
    }
    public String getSexo() {
        return sexo;
    }
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }
    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }
    public ArrayList<String> getListaMedicamentosAlergico() {
        return listaMedicamentosAlergico;
    }
    public void setListaMedicamentosAlergico(ArrayList<String> listaMedicamentosAlergico) {
        this.listaMedicamentosAlergico = listaMedicamentosAlergico;
    }
}