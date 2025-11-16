package pe.edu.vallegrande.view;

import pe.edu.vallegrande.model.Usuario;

import javax.swing.*;
import java.awt.*;

public class UsuarioPanelView extends JFrame {

    public UsuarioPanelView(Usuario usuario) {
        setTitle("Panel Usuario - " + usuario.getNombre());
        setSize(400,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(0,1,5,5));

        add(new JLabel("Nombre: " + usuario.getNombre() + " " + usuario.getApellido()));
        add(new JLabel("DNI: " + usuario.getDni()));
        add(new JLabel("Correo: " + usuario.getCorreo()));
        add(new JLabel("Teléfono: " + usuario.getTelefono()));
        add(new JLabel("Rol: " + usuario.getRol()));

        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.addActionListener(e -> {
            dispose();
            new LoginView().setVisible(true);
        });
        add(btnCerrar);
    }
}
