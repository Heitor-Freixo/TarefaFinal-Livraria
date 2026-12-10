package clube.texto;

import clube.dao.EncontroDao;
import clube.modelo.Encontro;
import java.time.LocalDate;

public class TxtFileEncontroDao extends ArquivoTexto<Encontro> implements EncontroDao {
    public TxtFileEncontroDao() {
        super("encontro.txt", 4);
    }

    @Override
    protected Encontro ler(String[] campos) {
        return new Encontro(Integer.parseInt(campos[0]), LocalDate.parse(campos[1]), Integer.parseInt(campos[2]), Integer.parseInt(campos[3]));
    }

    @Override
    protected String[] campos(Encontro registro) {
        return new String[] {String.valueOf(registro.getId()), String.valueOf(registro.getData()), String.valueOf(registro.getLivroId()), String.valueOf(registro.getMediadorId())};
    }

    @Override
    protected boolean referenciasValidas(Encontro registro) {
        return new TxtFileLivroDao().contem(registro.getLivroId())
                && new TxtFileParticipanteDao().contem(registro.getMediadorId());
    }
}
