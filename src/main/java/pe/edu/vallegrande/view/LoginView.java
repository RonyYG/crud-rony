package pe.edu.vallegrande.view;

import pe.edu.vallegrande.controller.UsuarioController;
import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;

public class LoginView extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JButton btnRegistrarse; // NUEVO
    private final UsuarioController controller = new UsuarioController();

    public LoginView() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Login");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(50, 50, 100, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(150, 50, 180, 25);
        add(txtCorreo);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(50, 100, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 100, 180, 25);
        add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(120, 160, 150, 30);
        add(btnIngresar);

        // NUEVO: Botón registrar
        btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setBounds(120, 210, 150, 30);
        add(btnRegistrarse);

        btnIngresar.addActionListener(e -> login());
        btnRegistrarse.addActionListener(e -> abrirRegistro());
    }

    private void login() {
        String correo = txtCorreo.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (correo.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese correo y contraseña");
            return;
        }

        Usuario usuario = controller.login(correo, password);

        if (usuario != null) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido, " + usuario.getNombre() + "!");
            new AdminPanelView(usuario).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Correo o contraseña incorrecta");
        }
    }

    private void abrirRegistro() {
        new RegistroView().setVisible(true); // Abre ventana de registro
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }
}
