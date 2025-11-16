package pe.edu.vallegrande.view;

import pe.edu.vallegrande.controller.UsuarioController;
import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminPanelView extends JFrame {

    private JTable tableUsuarios;
    private DefaultTableModel tableModel;

    private JButton btnAgregar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnRefrescar;

    private UsuarioController controller = new UsuarioController();

    public AdminPanelView() {
        initComponents();
        cargarUsuarios();
    }
    private Usuario usuario;

    public AdminPanelView(Usuario usuario) {
        this.usuario = usuario;
        initComponents();
    }

    private void initComponents() {
        setTitle("Panel Administrativo");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // ---------------------------
        // Tabla de usuarios
        // ---------------------------
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Apellido", "Correo", "Dirección", "Teléfono", "Rol", "Activo"}, 0
        );

        tableUsuarios = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(tableUsuarios);
        scroll.setBounds(20, 100, 850, 330);
        add(scroll);

        // ---------------------------
        // Botones
        // ---------------------------
        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(20, 30, 120, 30);
        add(btnAgregar);

        btnEditar = new JButton("Editar");
        btnEditar.setBounds(160, 30, 120, 30);
        add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(300, 30, 120, 30);
        add(btnEliminar);

        btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setBounds(440, 30, 120, 30);
        add(btnRefrescar);

        // ---------------------------
        // Acciones de botones
        // ---------------------------
        btnAgregar.addActionListener(e -> {
            RegistroView reg = new RegistroView();
            reg.setVisible(true);
        });

        btnEditar.addActionListener(e -> editarUsuario());

        btnEliminar.addActionListener(e -> eliminarUsuario());

        btnRefrescar.addActionListener(e -> cargarUsuarios());
    }

    // ---------------------------
    // MÉTODO PARA CARGAR LA TABLA
    // ---------------------------
    private void cargarUsuarios() {
        List<Usuario> lista = controller.listar();
        tableModel.setRowCount(0);

        for (Usuario u : lista) {
            tableModel.addRow(new Object[]{
                    u.getId(),
                    u.getNombre(),
                    u.getApellido(),
                    u.getCorreo(),
                    u.getDireccion(),
                    u.getTelefono(),
                    u.getRol(),
                    u.isActivo() ? "Sí" : "No"
            });
        }
    }

    // ---------------------------
    // EDITAR USUARIO
    // ---------------------------
    private void editarUsuario() {
        int fila = tableUsuarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario para editar");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(fila, 0).toString());
        Usuario usuario = controller.buscarPorId(id);

        if (usuario != null) {
            RegistroView reg = new RegistroView(usuario);
            reg.setVisible(true);
        }
    }

    // ---------------------------
    // ELIMINAR USUARIO
    // ---------------------------
    private void eliminarUsuario() {
        int fila = tableUsuarios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario a eliminar");
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(fila, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que quieres eliminar este usuario?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado");
                cargarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar usuario");
            }
        }
    }
}
