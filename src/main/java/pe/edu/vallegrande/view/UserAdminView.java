package pe.edu.vallegrande.view;

import pe.edu.vallegrande.controller.UsuarioController;
import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserAdminView extends JFrame {

    private UsuarioController controller = new UsuarioController();

    public UserAdminView(Usuario admin) {
        setTitle("Panel de Administración - " + admin.getNombre());
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Etiqueta de bienvenida
        JLabel lblBienvenida = new JLabel("Bienvenido Admin: " + admin.getNombre(), SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblBienvenida, BorderLayout.NORTH);

        // Tabla con datos de usuarios
        String[] columnas = {"ID", "Nombre", "Apellido", "DNI", "Correo", "Rol", "Activo"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Cargar datos
        cargarUsuarios(model);

        // Botón cerrar sesión
        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });
        add(btnCerrar, BorderLayout.SOUTH);
    }

    private void cargarUsuarios(DefaultTableModel model) {
        List<Usuario> usuarios = controller.listar();
        for (Usuario u : usuarios) {
            Object[] fila = {
                    u.getId(),
                    u.getNombre(),
                    u.getApellido(),
                    u.getDni(),
                    u.getCorreo(),
                    u.getRol(),
                    u.isActivo() ? "Sí" : "No"
            };
            model.addRow(fila);
        }
    }

    // Para pruebas
    public static void main(String[] args) {
        // Crear usuario admin de prueba
        Usuario adminPrueba = new Usuario();
        adminPrueba.setNombre("Administrador");
        adminPrueba.setRol("Admin");

        SwingUtilities.invokeLater(() -> new UserAdminView(adminPrueba).setVisible(true));
    }
}
