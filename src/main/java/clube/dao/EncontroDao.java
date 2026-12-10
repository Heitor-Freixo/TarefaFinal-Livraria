package clube.dao;

import clube.modelo.Encontro;
import clube.modelo.Entidade;
import java.util.ArrayList;

public interface EncontroDao {
    ArrayList<Encontro> getLista();
    Encontro buscar(Entidade chave);
    boolean inserir(Encontro registro);
    boolean alterar(Encontro registro);
    boolean excluir(Entidade chave);
}
