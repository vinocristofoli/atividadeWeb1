package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> buscarPorEmailESenha(String email, String senha);

    boolean cadastrar(Usuario usuario);
}
