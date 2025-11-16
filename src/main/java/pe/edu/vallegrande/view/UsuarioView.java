package pe.edu.vallegrande.view;

import pe.edu.vallegrande.controller.UsuarioController;
import pe.edu.vallegrande.model.Usuario;
import pe.edu.vallegrande.tablemodel.UsuarioTableModel;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class UsuarioView extends JFrame {

    private JTable tablaUsuarios;
    private UsuarioTableModel tableModel;
    private JButton btnAgregar;
    private JButton btnEliminar;
    private JButton btnModificar;

    private UsuarioController controller = new UsuarioController();

    public UsuarioView() {
        setTitle("Gestión de Usuarios");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Tabla con datos desde MySQL
        List<Usuario> usuarios = controller.listar();
        tableModel = new UsuarioTableModel(usuarios);
        tablaUsuarios = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        scrollPane.setBounds(20, 20, 550, 350);
        add(scrollPane);

        // Botón Agregar
        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(20, 400, 100, 30);
        add(btnAgregar);

        // Botón Eliminar
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(140, 400, 100, 30);
        add(btnEliminar);

        // Botón Modificar
        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(260, 400, 100, 30);
        add(btnModificar);

        // Acción Agregar
        btnAgregar.addActionListener(e -> {
            Usuario nuevo = new Usuario(
                    0,                          // id
                    "Nuevo",                    // nombre
                    "Usuario",                  // apellido
                    "00000000",                 // dni
                    LocalDate.of(2000, 1, 1),  // fechaNacimiento
                    "M",                        // sexo
                    "",                         // direccion
                    "",                         // telefono
                    "nuevo@mail.com",           // correo
                    "1234",                     // password
                    "Empleado",                 // rol
                    LocalDate.now(),            // fechaIngreso
                    true                        // activo
            );
            controller.insertar(nuevo);
            recargarTabla();
        });

        // Acción Eliminar
        btnEliminar.addActionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                Usuario seleccionado = tableModel.getUsuarioAt(fila);
                controller.eliminar(seleccionado.getId());
                recargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un usuario para eliminar");
            }
        });

        // Acción Modificar
        btnModificar.addActionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                Usuario seleccionado = tableModel.getUsuarioAt(fila);
                ModificarUsuarioDialog dialog = new ModificarUsuarioDialog(this, seleccionado);
                dialog.setVisible(true);
                controller.actualizar(seleccionado);
                recargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un usuario para modificar");
            }
        });
    }

    private void recargarTabla() {
        tableModel.setUsuarios(controller.listar());
        tableModel.fireTableDataChanged();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UsuarioView view = new UsuarioView();
            view.setVisible(true);
        });
    }
}
