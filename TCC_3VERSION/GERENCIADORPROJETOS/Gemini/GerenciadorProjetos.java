
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class GerenciadorProjetos {
    private List<Quadro> quadros = new ArrayList<>();

    // --- Operações de Quadro ---
    public void criarQuadro(String nome, String desc) { quadros.add(new Quadro(nome, desc)); }
    
    public void listarQuadros() {
        for (int i = 0; i < quadros.size(); i++) {
            System.out.println(i + ": " + quadros.get(i).nome + " - " + quadros.get(i).descricao);
        }
    }

    public Quadro getQuadro(int index) { return quadros.get(index); }
    
    public void excluirQuadro(int index) { quadros.remove(index); }

    // --- Operações de Lista ---
    public void adicionarLista(Quadro q, String nome) { q.listas.add(new Lista(nome)); }
    
    public void excluirLista(Quadro q, int index) { q.listas.remove(index); }

    // --- Operações de Cartão ---
    public void adicionarCartao(Lista l, String tit, String desc, LocalDate data) {
        l.cartoes.add(new Cartao(tit, desc, data));
    }

    public void moverCartao(Quadro q, int listaOrigemIdx, int cartaoIdx, int listaDestinoIdx) {
        Cartao c = q.listas.get(listaOrigemIdx).cartoes.remove(cartaoIdx);
        q.listas.get(listaDestinoIdx).cartoes.add(c);
    }

    private static class ArrayList {

        public ArrayList() {
        }
    }
}