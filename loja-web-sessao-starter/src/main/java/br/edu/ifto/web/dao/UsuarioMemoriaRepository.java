package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioMemoriaRepository {
    private static final List<Usuario> usuarios = new ArrayList<>();

    static {
        usuarios.add(new Usuario("Carlos Lima", "carlos@gmail.com", "123456"));
    }

    public Usuario autenticar(String email, String senha) {
        if (email == null || senha == null) {
            return null;    
        }

        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(email.trim()) && usuario.getSenha().equals(senha)) {
                return usuario;
            }
        }
        return null;
    }

    public boolean cadastrar(Usuario novoUsuario) {
        if (novoUsuario == null || novoUsuario.getEmail() == null || buscarPorEmail(novoUsuario.getEmail()) != null) {
            return false;
        }
        return usuarios.add(novoUsuario);
    }

    public Usuario buscarPorEmail(String email) {
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(email.trim())) {
                return usuario;
            }
        }
        return null;
    }
}