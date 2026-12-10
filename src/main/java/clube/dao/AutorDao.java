package clube.dao;

import clube.modelo.Autor;
import clube.modelo.Entidade;
import java.util.ArrayList;

public interface AutorDao {
    ArrayList<Autor> getLista();
    Autor buscar(Entidade chave);
    boolean inserir(Autor registro);
    boolean alterar(Autor registro);
    boolean excluir(Entidade chave);
}
