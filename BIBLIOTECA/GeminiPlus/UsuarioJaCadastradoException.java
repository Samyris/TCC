class UsuarioJaCadastradoException extends RuntimeException {
    public UsuarioJaCadastradoException(String mensagem) { super(mensagem); }
}

class EntidadeNaoEncontradaException extends RuntimeException {
    public EntidadeNaoEncontradaException(String mensagem) { super(mensagem); }
}

class LivroIndisponivelException extends RuntimeException {
    public LivroIndisponivelException(String mensagem) { super(mensagem); }
}