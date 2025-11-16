package pe.edu.vallegrande.view;

import pe.edu.vallegrande.controller.UsuarioController;
import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class RegistroView extends JFrame {

    private JTextField txtNombre, txtApellido, txtCorreo, txtDireccion, txtTelefono;
    private JPasswordField txtPassword;
    private JButton btnRegistrar;

    private UsuarioController controller = new UsuarioController();
    private Usuario usuario; // Para edición

    // Constructor para nuevo usuario
    public RegistroView() {
        this(null);
    }

    // Constructor para editar usuario existente
    public RegistroView(Usuario usuario) {
        this.usuario = usuario;
        initComponents();
        if (usuario != null) cargarDatos();
    }

    private void initComponents() {
        setTitle(usuario == null ? "Registro de Usuario" : "Editar Usuario");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245)); // Fondo gris claro

        Font fontLabel = new Font("Arial", Font.BOLD, 14);
        Font fontField = new Font("Arial", Font.PLAIN, 14);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(fontLabel);
        lblNombre.setBounds(50, 30, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setFont(fontField);
        txtNombre.setBounds(160, 30, 200, 25);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(fontLabel);
        lblApellido.setBounds(50, 70, 100, 25);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setFont(fontField);
        txtApellido.setBounds(160, 70, 200, 25);
        add(txtApellido);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setFont(fontLabel);
        lblCorreo.setBounds(50, 110, 100, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setFont(fontField);
        txtCorreo.setBounds(160, 110, 200, 25);
        add(txtCorreo);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(fontLabel);
        lblPassword.setBounds(50, 150, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(fontField);
        txtPassword.setBounds(160, 150, 200, 25);
        add(txtPassword);

        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setFont(fontLabel);
        lblDireccion.setBounds(50, 190, 100, 25);
        add(lblDireccion);

        txtDireccion = new JTextField();
        txtDireccion.setFont(fontField);
        txtDireccion.setBounds(160, 190, 200, 25);
        add(txtDireccion);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(fontLabel);
        lblTelefono.setBounds(50, 230, 100, 25);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setFont(fontField);
        txtTelefono.setBounds(160, 230, 200, 25);
        add(txtTelefono);

        btnRegistrar = new JButton(usuario == null ? "Registrar" : "Actualizar");
        btnRegistrar.setBounds(140, 290, 150, 35);
        btnRegistrar.setBackground(new Color(0, 123, 255));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            if (usuario == null) registrar();
            else actualizar();
        });
    }

    private void cargarDatos() {
        txtNombre.setText(usuario.getNombre());
        txtApellido.setText(usuario.getApellido());
        txtCorreo.setText(usuario.getCorreo());
        txtPassword.setText(""); // No mostrar hash
        txtDireccion.setText(usuario.getDireccion());
        txtTelefono.setText(usuario.getTelefono());
    }

    private void registrar() {
        if (!validarCampos()) return;

        Usuario nuevo = new Usuario();
        nuevo.setNombre(txtNombre.getText().trim());
        nuevo.setApellido(txtApellido.getText().trim());
        nuevo.setCorreo(txtCorreo.getText().trim());
        nuevo.setPassword(new String(txtPassword.getPassword()).trim());
        nuevo.setDireccion(txtDireccion.getText().trim());
        nuevo.setTelefono(txtTelefono.getText().trim());
        nuevo.setRol("Empleado");
        nuevo.setActivo(true);
        nuevo.setFechaIngreso(LocalDate.now());
        nuevo.setFechaNacimiento(LocalDate.now());

        boolean exito = controller.insertar(nuevo);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            LoginView login = new LoginView();
            login.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar usuario. Verifica tus datos.");
        }
    }

    private void actualizar() {
        usuario.setNombre(txtNombre.getText().trim());
        usuario.setApellido(txtApellido.getText().trim());
        usuario.setCorreo(txtCorreo.getText().trim());
        String pass = new String(txtPassword.getPassword()).trim();
        if (!pass.isEmpty()) usuario.setPassword(pass);
        usuario.setDireccion(txtDireccion.getText().trim());
        usuario.setTelefono(txtTelefono.getText().trim());

        boolean exito = controller.actualizar(usuario);
        if (exito) {
            JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar usuario");
        }
    }

    // Validación básica de campos obligatorios
    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() ||
                txtApellido.getText().trim().isEmpty() ||
                txtCorreo.getText().trim().isEmpty() ||
                txtPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Nombre, Apellido, Correo y Contraseña son obligatorios");
            return false;
        }
        return true;
    }
}
