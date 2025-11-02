import javax.swing.JOptionPane;
import clases.*;
import clases.empleado.*;


public class Procesos {
    private ModeloDatos modeloDatos;

    public Procesos() {
        modeloDatos = new ModeloDatos();
    }

    public void presentarMenuOpciones() {
        String menu = "MENU HOSPITAL\n\n";
        menu += "1. Registrar Paciente\n";
        menu += "2. Registrar Empleado\n";
        menu += "3. Registrar Cita Medica\n";
        menu += "4. Imprimir Informacion\n";
        menu += "5. Consultar Persona Individual\n";
        menu += "6. Salir\n\n";
        menu += "Ingrese una Opcion\n";

        int opcion = 0;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (opcion) {
                case 1: registrarPaciente(); break;
                case 2: registrarEmpleado(); break;
                case 3: registrarCitaMedica(); break;
                case 4: imprimirInformacion(); break;
                case 5: consultarIndividual(); break;
                case 6: System.out.println("El sistema ha terminado!"); break;
                default: System.out.println("No existe el codigo, verifique nuevamente");
            }
        } while (opcion != 6);
    }

    private void registrarPaciente() {
        Paciente paciente = new Paciente();
        paciente.registrarDatos();
        if (modeloDatos.pacientes.containsKey(paciente.getNumeroDeDNI())) {
            JOptionPane.showMessageDialog(null, "Paciente duplicado. No se puede registrar.");
            return;
        }
        modeloDatos.pacientes.put(paciente.getNumeroDeDNI(), paciente);
        System.out.println("Se ha registrado el paciente satisfactoriamente");
    }

    private void registrarEmpleado() {
        int tipo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el tipo de Empleado\n1. Empleado Eventual\n2. Empleado Planilla\n3. Medico"));
        switch (tipo) {
            case 1:
                EmpleadoEventual ee = new EmpleadoEventual();
                ee.registrarDatos();
                if (modeloDatos.empleadosEventuales.containsKey(ee.getNumeroDeDNI())) {
                    JOptionPane.showMessageDialog(null, "Empleado eventual duplicado.");
                    return;
                }
                modeloDatos.empleadosEventuales.put(ee.getNumeroDeDNI(), ee);
                System.out.println("Se ha registrado el empleado eventual satisfactoriamente");
                break;
            case 2:
                EmpleadoPlanilla ep = new EmpleadoPlanilla();
                ep.registrarDatos();
                if (modeloDatos.empleadosPlanilla.containsKey(ep.getNumeroDeDNI())) {
                    JOptionPane.showMessageDialog(null, "Empleado planilla duplicado.");
                    return;
                }
                modeloDatos.empleadosPlanilla.put(ep.getNumeroDeDNI(), ep);
                System.out.println("Se ha registrado el empleado planilla satisfactoriamente");
                break;
            case 3:
                Medico m = new Medico();
                m.registrarDatos();
                if (modeloDatos.medicos.containsKey(m.getNumeroDeDNI())) {
                    JOptionPane.showMessageDialog(null, "Medico duplicado.");
                    return;
                }
                modeloDatos.medicos.put(m.getNumeroDeDNI(), m);
                System.out.println("Se ha registrado el medico satisfactoriamente");
                break;
            default:
                System.out.println("El tipo de empleado no es valido!");
        }
    }

    private void registrarCitaMedica() {
        String dniPaciente = JOptionPane.showInputDialog("Ingrese el documento del paciente");
        Paciente paciente = modeloDatos.consultarPaciente(dniPaciente); // Adición para requisito 5: Usa método de consulta individual
        if (paciente == null) {
            System.out.println("El paciente no se encuentra registrado!");
            return;
        }

        String nombreMedico = JOptionPane.showInputDialog("Ingrese el nombre del medico");
        Medico medico = modeloDatos.consultarMedicoPorNombre(nombreMedico);
        if (medico == null) {
            System.out.println("El medico no se encuentra registrado!");
            return;
        }

        String fechaCita = JOptionPane.showInputDialog("Ingrese la fecha de la cita");
        String horaCita = JOptionPane.showInputDialog("Ingrese la hora de la cita");
        String motivo = JOptionPane.showInputDialog("Ingrese el motivo de la cita");

        CitaMedica cita = new CitaMedica(
            paciente.getNumeroDeDNI() + " " + paciente.getNombre() + " " + paciente.getApellido(),
            medico.getNombre() + " " + medico.getApellido(),
            fechaCita, horaCita, motivo, paciente, medico
        );
        modeloDatos.citasMedicas.add(cita);
        System.out.println("Se ha registrado la cita satisfactoriamente");
    }

    private void imprimirInformacion() {
        String menu = "1. Listar Pacientes\n2. Listar Empleados Eventuales\n3. Listar Empleados Planilla\n4. Listar Medicos\n5. Listar Citas Medicas\nIngrese una opcion:";
        int opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
        switch (opcion) {
            case 1: modeloDatos.imprimirPacientes(); break;
            case 2: modeloDatos.imprimirEmpleadosEventuales(); break;
            case 3: modeloDatos.imprimirEmpleadosPlanilla(); break;
            case 4: modeloDatos.imprimirMedicos(); break;
            case 5: modeloDatos.imprimirCitasMedicas(); break;
            default: System.out.println("No existe esa opcion!");
        }
    }

    private void consultarIndividual() {
        String dni = JOptionPane.showInputDialog("Ingrese el DNI a consultar");
        Paciente p = modeloDatos.consultarPaciente(dni);
        if (p != null) {
            p.imprimirDatosPersona("");
            return;
        }
        EmpleadoEventual ee = modeloDatos.consultarEmpleadoEventual(dni);
        if (ee != null) {
            ee.imprimirDatosPersona("");
            return;
        }
        EmpleadoPlanilla ep = modeloDatos.consultarEmpleadoPlanilla(dni);
        if (ep != null) {
            ep.imprimirDatosPersona("");
            return;
        }
        Medico m = modeloDatos.consultarMedico(dni);
        if (m != null) {
            m.imprimirDatosPersona("");
            return;
        }
        System.out.println("No se encontró persona con ese DNI.");
    }
}