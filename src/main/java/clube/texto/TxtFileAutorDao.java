package clube.texto;

import clube.dao.AutorDao;
import clube.modelo.Autor;

public class TxtFileAutorDao extends ArquivoTexto<Autor> implements AutorDao {
    public TxtFileAutorDao() {
        super("autor.txt", 2);
    }

    @Override
    protected Autor ler(String[] campos) {
        return new Autor(Integer.parseInt(campos[0]), campos[1]);
    }

    @Override
    protected String[] campos(Autor registro) {
        return new String[] {String.valueOf(registro.getId()), registro.getNome()};
    }

    @Override
    protected boolean emUso(int id) {
        return new TxtFileLivroDao().getLista().stream().anyMatch(l -> l.getAutorId() == id);
    }
}
