package clube.texto;

import clube.dao.*;

public class TxtFileDaoFactory extends DaoFactory {
    @Override
    public AutorDao getAutorDao() {
        return new TxtFileAutorDao();
    }

    @Override
    public LivroDao getLivroDao() {
        return new TxtFileLivroDao();
    }

    @Override
    public ParticipanteDao getParticipanteDao() {
        return new TxtFileParticipanteDao();
    }

    @Override
    public EncontroDao getEncontroDao() {
        return new TxtFileEncontroDao();
    }
}
