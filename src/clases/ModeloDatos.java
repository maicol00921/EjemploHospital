package clases;
import clases.empleado.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ModeloDatos {
    public HashMap<String, Paciente> pacientes = new HashMap<>();
    public HashMap<String, EmpleadoPlanilla> empleadosPlanilla = new HashMap<>();
    public HashMap<String, EmpleadoEventual> empleadosEventuales = new HashMap<>();
    public HashMap<String, Medico> medicos = new HashMap<>();
    public ArrayList<CitaMedica> citasMedicas = new ArrayList<>();

    public void imprimirPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        for (Paciente p : pacientes.values()) {
            p.imprimirDatosPersona("");
        }
    }

    public void imprimirEmpleadosEventuales() {
        if (empleadosEventuales.isEmpty()) {
            System.out.println("No hay empleados eventuales registrados.");
            return;
        }
        for (EmpleadoEventual e : empleadosEventuales.values()) {
            e.imprimirDatosPersona("");
        }
    }

    public void imprimirEmpleadosPlanilla() {
        if (empleadosPlanilla.isEmpty()) {
            System.out.println("No hay empleados por planilla registrados.");
        } else {
            System.out.println("Empleados por Planilla:");
            for (EmpleadoPlanilla e : empleadosPlanilla.values()) {
                e.imprimirDatosPersona("");
            }
        }
        if (!medicos.isEmpty()) {
            System.out.println("\nMédicos (tipo especial de empleados por planilla):");
            for (Medico m : medicos.values()) {
                m.imprimirDatosPersona("");
            }
        } else if (empleadosPlanilla.isEmpty()) {
            System.out.println("No hay médicos registrados.");
        }
    }

    public void imprimirMedicos() {
        if (medicos.isEmpty()) {
            System.out.println("No hay medicos registrados.");
            return;
        }
        for (Medico m : medicos.values()) {
            m.imprimirDatosPersona("");
        }
    }

    public void imprimirCitasMedicas() {
        if (citasMedicas.isEmpty()) {
            System.out.println("No hay citas medicas registradas.");
            return;
        }
        for (CitaMedica c : citasMedicas) {
            c.imprimirInformacionCitaMedica();
        }
    }

    public Paciente consultarPaciente(String dni) {
        return pacientes.get(dni);
    }

    public EmpleadoEventual consultarEmpleadoEventual(String dni) {
        return empleadosEventuales.get(dni);
    }

    public EmpleadoPlanilla consultarEmpleadoPlanilla(String dni) {
        return empleadosPlanilla.get(dni);
    }

    public Medico consultarMedico(String dni) {
        return medicos.get(dni);
    }

    public Medico consultarMedicoPorNombre(String nombreCompleto) {
        for (Medico m : medicos.values()) {
            if ((m.getNombre() + " " + m.getApellido()).equalsIgnoreCase(nombreCompleto)) {
                return m;
            }
        }
        return null;
    }
}