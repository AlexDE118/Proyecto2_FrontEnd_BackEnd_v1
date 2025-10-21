import logic.Service;
import hospital.logic.Usuario;
import presentacion.Sesion;
import presentacion.dashboard.View2;
import presentacion.doctor.Controller;
import presentacion.doctor.Model;
import presentacion.doctor.View;
import presentacion.medicamentos.MedicamentosController;
import presentacion.medicamentos.MedicamentosModel;
import presentacion.medicamentos.View3;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Application {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) { ex.printStackTrace(); }

        // ----- INICIALIZACIÓN DE VISTAS, MODELOS Y CONTROLADORES -----

        // DOCTORES
        View doctorView = new View();
        Model doctorModel = new Model();
        Controller controllerDoctor = new Controller(doctorView, doctorModel);

        // FARMACEUTAS
        presentacion.farmaceuta.View farmaceutaView = new presentacion.farmaceuta.View();
        presentacion.farmaceuta.Model farmaceutaModel = new presentacion.farmaceuta.Model();
        presentacion.farmaceuta.Controller controllerFarmaceuta = new presentacion.farmaceuta.Controller(farmaceutaView, farmaceutaModel);

        // PACIENTES
        presentacion.paciente.View pacienteView = new presentacion.paciente.View();
        presentacion.paciente.Model pacienteModel = new presentacion.paciente.Model();
        presentacion.paciente.Controller pacienteController = new presentacion.paciente.Controller(pacienteView, pacienteModel);

        // MEDICAMENTOS
        MedicamentosModel medicamentosModel = new MedicamentosModel();
        View3 medicamentosView = new View3();
        MedicamentosController medicamentosController = new MedicamentosController(medicamentosView, medicamentosModel);

        // PRESCRIPCIÓN
        presentacion.prescripcion.View prescripcionView = new presentacion.prescripcion.View();
        presentacion.prescripcion.Model prescripcionModel = new presentacion.prescripcion.Model();
        presentacion.prescripcion.Controller prescripcionController = new presentacion.prescripcion.Controller(prescripcionView, prescripcionModel);

        // DASHBOARD
        View2 dashboardView = new View2();
        presentacion.dashboard.Model dashboardModel = new presentacion.dashboard.Model();
        presentacion.dashboard.Controller dashboardController = new presentacion.dashboard.Controller(dashboardModel, dashboardView);

        // DESPACHO
        presentacion.despacho.View despachoView = new presentacion.despacho.View();
        presentacion.despacho.Model despachoModel = new presentacion.despacho.Model();
        presentacion.despacho.Controller controllerDespacho = new presentacion.despacho.Controller(despachoModel, despachoView);

        // LOGIN
        presentacion.login.View loginView = new presentacion.login.View();
        presentacion.login.Model loginModel = new presentacion.login.Model();
        presentacion.login.Controller loginController = new presentacion.login.Controller(loginView, loginModel);

        //HISTORICO
        presentacion.historico.View historicoView = new presentacion.historico.View();
        presentacion.historico.Model historicoModel = new presentacion.historico.Model();
        presentacion.historico.Controller historicoController = new presentacion.historico.Controller(historicoView,historicoModel);


        // ACERCA DE
        presentacion.AcercaDe.View acercaDeView = new presentacion.AcercaDe.View();

        // ----- CREAR EL FRAME PRINCIPAL CON TABBED PANE -----
        JFrame window = new JFrame("Proyecto_1");
        JTabbedPane tabbedPane = new JTabbedPane();
        window.setSize(1300, 500);
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.setContentPane(tabbedPane);

        // AGREGAR TODOS LOS TABS
        tabbedPane.addTab("Doctores", doctorView.getMedicos_JPanel());
        tabbedPane.addTab("Medicamentos", medicamentosView.getMedicamentos_JPanel());
        tabbedPane.addTab("Farmaceutas", farmaceutaView.getFarmaceutaPanel());
        tabbedPane.addTab("Pacientes", pacienteView.getPacientesJPanel());
        tabbedPane.addTab("Prescripcion", prescripcionView.getPrescripcionJPanel());
        tabbedPane.addTab("Despacho", despachoView.getDespacho_JPanel());
        tabbedPane.addTab("Dashboard", dashboardView.getDashboard_JPanel());
        tabbedPane.addTab("Historico",historicoView.getHistoricoJPanel());
        tabbedPane.addTab("Acerca de", acercaDeView.getAcercaDeJPanel());


        for (int i = 0; i < tabbedPane.getTabCount(); i++) {
            tabbedPane.setEnabledAt(i, false);
        }


        JDialog loginDialog = new JDialog(window, "Login", true);
        loginDialog.setContentPane(loginView.getLoginJPanel());
        loginDialog.pack();
        loginDialog.setLocationRelativeTo(window);




        loginView.getLogInButton().addActionListener(e -> {

            String idIngresado = loginView.getIdTextField().getText();
            String claveIngresada = new String(loginView.getPasswordField1().getText());



            Usuario u = new Usuario();
            u.setId(idIngresado);
            u.setClave(claveIngresada);

            try {

                Usuario usuarioReal = loginController.login(u);


                Sesion.setUsuario(usuarioReal);


                String tipo = Sesion.getUsuario().getUserType();





                switch (tipo) {
                    case "Doctor":
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Prescripcion"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Dashboard"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Historico"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Acerca de"), true);
                        break;
                    case "Farmaceuta":
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Despacho"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Dashboard"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Historico"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Acerca de"), true);
                        break;
                    case "Admin":
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Doctores"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Farmaceutas"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Pacientes"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Medicamentos"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Dashboard"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Historico"), true);
                        tabbedPane.setEnabledAt(tabbedPane.indexOfTab("Acerca de"), true);
                        break;
                    default:
                        JOptionPane.showMessageDialog(window, "Usuario inválido");
                        return;
                }

                loginDialog.dispose();
                window.setVisible(true);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(loginDialog, "Error: " + ex.getMessage());
            }
        });


        loginDialog.setVisible(true);


        window.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                Service.instance().stop();
            }
        });
    }
}



