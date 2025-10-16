package pe.edu.vallegrande.controller;

import pe.edu.vallegrande.dao.UsuarioDAO;
import pe.edu.vallegrande.model.Usuario;

import java.util.List;

public class UsuarioController {

    private final UsuarioDAO dao;

    public UsuarioController() {
        dao = new UsuarioDAO();
    }

    // ======================================
    // MÉTODOS CRUD
    // ======================================

    public List<Usuario> listar() {
        return dao.listar();
    }

    public void insertar(Usuario usuario) {
        dao.insertar(usuario);
    }

    public void actualizar(Usuario usuario) {
        dao.actualizar(usuario);
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }
}
