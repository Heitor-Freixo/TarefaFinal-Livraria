package clube.dao;

import clube.modelo.Livro;
import clube.modelo.Entidade;
import java.util.ArrayList;

public interface LivroDao {
    ArrayList<Livro> getLista();
    Livro buscar(Entidade chave);
    boolean inserir(Livro registro);
    boolean alterar(Livro registro);
    boolean excluir(Entidade chave);
}
