package clube.dao;

import clube.texto.TxtFileDaoFactory;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public abstract class DaoFactory {
    public static final int CODIGO_SQLITE = 1;
    public static final int CODIGO_ARQUIVO_TEXTO = 2;
    public static final int CODIGO_POSTGRESQL = 3;

    public static DaoFactory getDaoFactory(int tipo) {
        return tipo == CODIGO_ARQUIVO_TEXTO ? new TxtFileDaoFactory() : null;
    }

    public static DaoFactory getDaoFactoryDeArquivoConfig() {
        Path arquivo = Path.of("conf", "configuracao.txt");
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            if (linhas.size() != 2 || !linhas.get(0).equals("[Default DAO Factory]")) {
                throw new IllegalStateException("Formato inválido em " + arquivo);
            }
            return getDaoFactory(Integer.parseInt(linhas.get(1).trim()));
        } catch (IOException | NumberFormatException erro) {
            throw new IllegalStateException("Falha ao ler " + arquivo, erro);
        }
    }

    public abstract AutorDao getAutorDao();
    public abstract LivroDao getLivroDao();
    public abstract ParticipanteDao getParticipanteDao();
    public abstract EncontroDao getEncontroDao();
}
