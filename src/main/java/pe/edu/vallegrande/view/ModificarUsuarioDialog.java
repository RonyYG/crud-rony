package pe.edu.vallegrande.view;

import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ModificarUsuarioDialog extends JDialog {

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtFechaNac;
    private JTextField txtSexo;
    private JButton btnActualizar;
    private Usuario usuario;

    public ModificarUsuarioDialog(JFrame parent, Usuario usuario) {
        super(parent, "Modificar Usuario", true);
        this.usuario = usuario;

        // Panel con GridBagLayout
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(usuario.getNombre(), 20);
        panel.add(txtNombre, gbc);

        // Apellido
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Apellido:"), gbc);
        gbc.gridx = 1;
        txtApellido = new JTextField(usuario.getApellido(), 20);
        panel.add(txtApellido, gbc);

        // DNI
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("DNI:"), gbc);
        gbc.gridx = 1;
        txtDni = new JTextField(usuario.getDni(), 20);
        panel.add(txtDni, gbc);

        // Fecha Nacimiento
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Fecha Nac. (yyyy-MM-dd):"), gbc);
        gbc.gridx = 1;
        txtFechaNac = new JTextField(usuario.getFechaNacimiento().toString(), 20);
        panel.add(txtFechaNac, gbc);

        // Sexo
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Sexo:"), gbc);
        gbc.gridx = 1;
        txtSexo = new JTextField(usuario.getSexo(), 20);
        panel.add(txtSexo, gbc);

        // Botón Actualizar
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        btnActualizar = new JButton("Actualizar");
        panel.add(btnActualizar, gbc);

        add(panel);
        pack();
        setLocationRelativeTo(parent);

        // Acción botón Actualizar con validación de fecha
        btnActualizar.addActionListener(e -> {
            try {
                usuario.setNombre(txtNombre.getText());
                usuario.setApellido(txtApellido.getText());
                usuario.setDni(txtDni.getText());
                usuario.setSexo(txtSexo.getText());
                usuario.setFechaNacimiento(LocalDate.parse(txtFechaNac.getText()));
                dispose();
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                        "Formato de fecha incorrecto. Usa yyyy-MM-dd",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
