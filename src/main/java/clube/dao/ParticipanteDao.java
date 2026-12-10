package clube.dao;

import clube.modelo.Participante;
import clube.modelo.Entidade;
import java.util.ArrayList;

public interface ParticipanteDao {
    ArrayList<Participante> getLista();
    Participante buscar(Entidade chave);
    boolean inserir(Participante registro);
    boolean alterar(Participante registro);
    boolean excluir(Entidade chave);
}
