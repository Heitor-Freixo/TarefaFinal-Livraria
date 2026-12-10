package clube.texto;

import clube.modelo.Entidade;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

abstract class ArquivoTexto<T extends Entidade> {
    private static final String CABECALHO = "[Número de registros]";
    private static final String REGISTROS = "[Registros]";
    private final Path arquivo;
    private final int largura;

    ArquivoTexto(String nome, int largura) {
        arquivo = Path.of("txt_data", nome);
        this.largura = largura;
    }

    protected abstract T ler(String[] campos);
    protected abstract String[] campos(T registro);

    protected boolean emUso(int id) {
        return false;
    }

    protected boolean referenciasValidas(T registro) {
        return true;
    }

    public ArrayList<T> getLista() {
        try {
            List<String> linhas = Files.readAllLines(arquivo);
            if (linhas.size() < 3 || !CABECALHO.equals(linhas.get(0))
                    || !REGISTROS.equals(linhas.get(2))) {
                throw new IllegalArgumentException();
            }
            int quantidade = Integer.parseInt(linhas.get(1));
            if (linhas.size() != 3L + (long) quantidade * largura) {
                throw new IllegalArgumentException();
            }

            ArrayList<T> lista = new ArrayList<>();
            Set<Integer> ids = new HashSet<>();
            for (int i = 3; i < linhas.size(); i += largura) {
                T registro = ler(linhas.subList(i, i + largura).toArray(new String[0]));
                if (registro.getId() <= 0 || !ids.add(registro.getId())) {
                    throw new IllegalArgumentException();
                }
                lista.add(registro);
            }
            return lista;
        } catch (IOException | RuntimeException erro) {
            throw new IllegalStateException("Falha ao ler " + arquivo
                    + ". Verifique o formato e as permissões.", erro);
        }
    }

    public T buscar(Entidade chave) {
        for (T registro : getLista()) {
            if (registro.getId() == chave.getId()) {
                return registro;
            }
        }
        return null;
    }

    boolean contem(int id) {
        return getLista().stream().anyMatch(r -> r.getId() == id);
    }

    public boolean inserir(T registro) {
        if (!referenciasValidas(registro)) {
            return false;
        }
        ArrayList<T> lista = getLista();
        int maior = lista.stream().mapToInt(Entidade::getId).max().orElse(0);
        int anterior = registro.getId();
        registro.setId(Math.addExact(maior, 1));
        lista.add(registro);
        try {
            salvar(lista);
            return true;
        } catch (RuntimeException erro) {
            registro.setId(anterior);
            throw erro;
        }
    }

    public boolean alterar(T registro) {
        if (!referenciasValidas(registro)) {
            return false;
        }
        ArrayList<T> lista = getLista();
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == registro.getId()) {
                lista.set(i, registro);
                salvar(lista);
                return true;
            }
        }
        return false;
    }

    public boolean excluir(Entidade chave) {
        ArrayList<T> lista = getLista();
        if (emUso(chave.getId()) || !lista.removeIf(r -> r.getId() == chave.getId())) {
            return false;
        }
        salvar(lista);
        return true;
    }

    private void salvar(List<T> lista) {
        List<String> linhas = new ArrayList<>();
        Collections.addAll(linhas, CABECALHO, String.valueOf(lista.size()), REGISTROS);
        for (T registro : lista) {
            Collections.addAll(linhas, campos(registro));
        }
        try {
            Path temporario = Files.createTempFile(arquivo.getParent(), "gravacao-", ".tmp");
            try {
                Files.write(temporario, linhas);
                Files.move(temporario, arquivo, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } finally {
                Files.deleteIfExists(temporario);
            }
        } catch (IOException erro) {
            throw new IllegalStateException("Falha ao salvar " + arquivo, erro);
        }
    }
}
