package clube.texto;

import clube.dao.ParticipanteDao;
import clube.modelo.Participante;

public class TxtFileParticipanteDao extends ArquivoTexto<Participante> implements ParticipanteDao {
    public TxtFileParticipanteDao() {
        super("participante.txt", 2);
    }

    @Override
    protected Participante ler(String[] campos) {
        return new Participante(Integer.parseInt(campos[0]), campos[1]);
    }

    @Override
    protected String[] campos(Participante registro) {
        return new String[] {String.valueOf(registro.getId()), registro.getNome()};
    }

    @Override
    protected boolean emUso(int id) {
        return new TxtFileEncontroDao().getLista().stream().anyMatch(e -> e.getMediadorId() == id);
    }
}
