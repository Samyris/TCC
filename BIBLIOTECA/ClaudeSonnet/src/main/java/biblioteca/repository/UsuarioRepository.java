package biblioteca.repository;

import biblioteca.model.Usuario;
import java.util.*;

public class UsuarioRepository {
    private Map<String, Usuario> usuarios = new LinkedHashMap<>();

    public void salvar(Usuario usuario) {
        usuarios.put(usuario.getCpf(), usuario);
    }

    public Optional<Usuario> buscarPorCpf(String cpf) {
        return Optional.ofNullable(usuarios.get(cpf));
    }

    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> resultado = new ArrayList<>();
        for (Usuario u : usuarios.values()) {
            if (u.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(u);
            }
        }
        return resultado;
    }

    public boolean existe(String cpf) {
        return usuarios.containsKey(cpf);
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios.values());
    }
}
