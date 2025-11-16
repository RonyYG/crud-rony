package pe.edu.vallegrande.controller;

import pe.edu.vallegrande.dao.LoginDAO;
import pe.edu.vallegrande.model.Usuario;

public class LoginController {

    private LoginDAO dao = new LoginDAO();

    public Usuario autenticar(String correo, String password) {
        return dao.login(correo, password);
    }
}
