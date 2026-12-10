package clube.texto;

import clube.dao.LivroDao;
import clube.modelo.Livro;

public class TxtFileLivroDao extends ArquivoTexto<Livro> implements LivroDao {
    public TxtFileLivroDao() {
        super("livro.txt", 3);
    }

    @Override
    protected Livro ler(String[] campos) {
        return new Livro(Integer.parseInt(campos[0]), campos[1], Integer.parseInt(campos[2]));
    }

    @Override
    protected String[] campos(Livro registro) {
        return new String[] {String.valueOf(registro.getId()), registro.getTitulo(), String.valueOf(registro.getAutorId())};
    }

    @Override
    protected boolean emUso(int id) {
        return new TxtFileEncontroDao().getLista().stream().anyMatch(e -> e.getLivroId() == id);
    }

    @Override
    protected boolean referenciasValidas(Livro registro) {
        return new TxtFileAutorDao().contem(registro.getAutorId());
    }
}
