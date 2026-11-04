package biblioteca.service;

import biblioteca.model.Usuario;
import biblioteca.repository.UsuarioRepository;
import biblioteca.util.Console;
import biblioteca.util.Validador;
import java.util.List;

public class UsuarioService {
    private UsuarioRepository usuarioRepo;

    public UsuarioService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    public boolean cadastrar(String cpf, String nome, String email, String telefone) {
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");

        if (!Validador.validarCpf(cpfLimpo)) {
            Console.erro("CPF inválido: " + cpf);
            return false;
        }
        String cpfFormatado = Validador.formatarCpf(cpfLimpo);

        if (usuarioRepo.existe(cpfFormatado)) {
            Console.erro("Usuário com CPF " + cpfFormatado + " já está cadastrado.");
            return false;
        }
        if (nome == null || nome.trim().isEmpty()) {
            Console.erro("Nome não pode ser vazio.");
            return false;
        }
        if (!Validador.validarEmail(email)) {
            Console.erro("E-mail inválido: " + email);
            return false;
        }

        Usuario usuario = new Usuario(cpfFormatado, nome.trim(), email.trim(), telefone.trim());
        usuarioRepo.salvar(usuario);
        Console.sucesso("Usuário \"" + nome + "\" cadastrado com sucesso!");
        return true;
    }

    public void listarTodos() {
        List<Usuario> usuarios = usuarioRepo.listarTodos();
        if (usuarios.isEmpty()) {
            Console.aviso("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println();
        for (Usuario u : usuarios) {
            Console.separador();
            System.out.println(u);
        }
        Console.separador();
        Console.info("Total: " + usuarios.size() + " usuário(s).");
    }

    public void buscarPorNome(String nome) {
        List<Usuario> usuarios = usuarioRepo.buscarPorNome(nome);
        if (usuarios.isEmpty()) {
            Console.aviso("Nenhum usuário com nome contendo \"" + nome + "\".");
            return;
        }
        for (Usuario u : usuarios) {
            Console.separador();
            System.out.println(u);
        }
        Console.separador();
    }

    public UsuarioRepository getRepo() { return usuarioRepo; }
}
