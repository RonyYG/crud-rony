package pe.edu.vallegrande.controller;

import pe.edu.vallegrande.dao.UsuarioDAO;
import pe.edu.vallegrande.model.Usuario;

import java.util.List;

public class UsuarioController {

    private final UsuarioDAO dao = new UsuarioDAO();

    // Insertar usuario
    public boolean insertar(Usuario u) {
        return dao.registrarUsuario(u);
    }

    // Listar usuarios
    public List<Usuario> listar() {
        return dao.listarUsuarios();
    }

    // Buscar usuario por ID
    public Usuario buscarPorId(int id) {
        return dao.buscarUsuarioPorId(id);
    }

    // Actualizar usuario
    public boolean actualizar(Usuario u) {
        return dao.actualizarUsuario(u);
    }

    // Eliminar usuario
    public boolean eliminar(int id) {
        return dao.eliminarUsuario(id);
    }

    // Login
    public Usuario login(String correo, String password) {
        return dao.login(correo, password);
    }
}
