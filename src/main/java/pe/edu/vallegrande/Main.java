package pe.edu.vallegrande;

import pe.edu.vallegrande.model.Usuario;
import pe.edu.vallegrande.view.AdminPanelView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Usuario user = new Usuario();
        user.setNombre("Rony");

        SwingUtilities.invokeLater(() -> {
            AdminPanelView panel = new AdminPanelView(user);
            panel.setVisible(true);
        });
    }
}
