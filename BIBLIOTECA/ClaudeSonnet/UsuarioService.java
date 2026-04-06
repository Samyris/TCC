import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioService {
    private List<Usuario> usuarios = new ArrayList<>();

    public String cadastrar(String cpf, String nome, String email, String telefone) {
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        if (cpfLimpo.length() != 11) return "ERRO: CPF inválido. Informe 11 dígitos.";
        if (buscarPorCpf(cpfLimpo).isPresent()) {
            return "ERRO: Usuário com CPF '" + formatarCpf(cpfLimpo) + "' já cadastrado.";
        }
        if (email == null || !email.contains("@")) return "ERRO: E-mail inválido.";
        usuarios.add(new Usuario(formatarCpf(cpfLimpo), nome.trim(), email.trim(), telefone.trim()));
        return "OK: Usuário '" + nome + "' cadastrado com sucesso!";
    }

    public Optional<Usuario> buscarPorCpf(String cpf) {
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        return usuarios.stream()
                .filter(u -> u.getCpf().replaceAll("[^0-9]", "").equals(cpfLimpo))
                .findFirst();
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

    private String formatarCpf(String cpf) {
        return cpf.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }
}
