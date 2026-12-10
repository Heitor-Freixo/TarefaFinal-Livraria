package clube;

import clube.dao.*;
import clube.modelo.*;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.*;
import java.util.*;
import java.util.function.*;

public class Console {
    private final Scanner entrada = new Scanner(System.in);
    private final AutorDao autores;
    private final LivroDao livros;
    private final ParticipanteDao participantes;
    private final EncontroDao encontros;
    private static final DateTimeFormatter DATA = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private Console(DaoFactory fabrica) {
        autores = fabrica.getAutorDao();
        livros = fabrica.getLivroDao();
        participantes = fabrica.getParticipanteDao();
        encontros = fabrica.getEncontroDao();
    }

    public static void main(String[] args) {
        try {
            DaoFactory fabrica = DaoFactory.getDaoFactoryDeArquivoConfig();
            if (fabrica == null) {
                System.out.println("Use o código 2 em conf/configuracao.txt.");
                return;
            }
            try (FileChannel canal = FileChannel.open(Path.of("txt_data", "sessao.lock"),
                    StandardOpenOption.CREATE, StandardOpenOption.WRITE);
                    FileLock trava = canal.tryLock()) {
                if (trava == null) {
                    System.out.println("O clube já está aberto em outro console.");
                    return;
                }
                new Console(fabrica).executar();
            }
        } catch (NoSuchElementException fim) {
            System.out.println("Entrada encerrada.");
        } catch (IOException | IllegalStateException erro) {
            System.out.println("Não foi possível abrir o clube. " + erro.getMessage());
        }
    }

    private void executar() {
        while (true) {
            System.out.println("\nCLUBE DO LIVRO\n1 Autores  |  2 Livros  |  3 Participantes  |  4 Encontros  |  0 Sair");
            switch (texto("Opção")) {
                case "1" -> menu("Autores", autores::getLista, autores::buscar, autores::inserir,
                        autores::alterar, autores::excluir, id -> new Autor(id, texto("Nome")));
                case "2" -> menu("Livros", livros::getLista, livros::buscar, livros::inserir,
                        livros::alterar, livros::excluir, this::lerLivro);
                case "3" -> menu("Participantes", participantes::getLista, participantes::buscar,
                        participantes::inserir, participantes::alterar, participantes::excluir,
                        id -> new Participante(id, texto("Nome")));
                case "4" -> menu("Encontros", encontros::getLista, encontros::buscar, encontros::inserir,
                        encontros::alterar, encontros::excluir, this::lerEncontro);
                case "0" -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private <T extends Entidade> void menu(String titulo, Supplier<ArrayList<T>> listar,
            Function<Entidade, T> buscar, Predicate<T> inserir, Predicate<T> alterar,
            Predicate<Entidade> excluir, IntFunction<T> formulario) {
        while (true) {
            System.out.println("\n" + titulo + "\n1 Listar  |  2 Buscar  |  3 Inserir  |  4 Alterar  |  5 Excluir  |  0 Voltar");
            String opcao = texto("Opção");
            try {
                switch (opcao) {
                    case "0" -> { return; }
                    case "1" -> mostrar(listar.get());
                    case "3" -> {
                        T novo = formulario.apply(0);
                        System.out.println(inserir.test(novo) ? "Registro inserido. ID " + novo.getId()
                                : "Confira os IDs relacionados.");
                    }
                    case "2", "4", "5" -> {
                        int id = numero("ID do registro");
                        T atual = buscar.apply(new Chave(id));
                        if (atual == null) {
                            System.out.println("Registro não encontrado.");
                            continue;
                        }
                        System.out.println(atual);
                        if (opcao.equals("4")) {
                            System.out.println(alterar.test(formulario.apply(id)) ? "Registro alterado."
                                    : "Alteração recusada. Confira os IDs relacionados.");
                        } else if (opcao.equals("5") && texto("Confirmar exclusão? (s/n)").equalsIgnoreCase("s")) {
                            System.out.println(excluir.test(atual) ? "Registro excluído."
                                    : "Exclusão recusada. O registro está em uso.");
                        }
                    }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalStateException erro) {
                System.out.println(erro.getMessage());
            }
        }
    }

    private Livro lerLivro(int id) {
        int autor = escolher("Autor", autores.getLista());
        return new Livro(id, texto("Título"), autor);
    }

    private Encontro lerEncontro(int id) {
        int livro = escolher("Livro", livros.getLista());
        int mediador = escolher("Participante mediador", participantes.getLista());
        while (true) {
            try {
                LocalDate data = LocalDate.parse(texto("Data do encontro (dd/mm/aaaa)"), DATA);
                return new Encontro(id, data, livro, mediador);
            } catch (DateTimeParseException erro) {
                System.out.println("Data inválida. Exemplo válido: 25/04/2027.");
            }
        }
    }

    private int escolher(String campo, List<? extends Entidade> opcoes) {
        if (opcoes.isEmpty()) {
            throw new IllegalStateException("Cadastre primeiro: " + campo + ".");
        }
        System.out.println(campo);
        mostrar(opcoes);
        int id = numero("ID");
        if (opcoes.stream().noneMatch(r -> r.getId() == id)) {
            throw new IllegalStateException("ID inexistente. Operação cancelada.");
        }
        return id;
    }

    private void mostrar(List<? extends Entidade> registros) {
        if (registros.isEmpty()) {
            System.out.println("Nenhum registro cadastrado.");
        }
        registros.forEach(System.out::println);
    }

    private int numero(String rotulo) {
        while (true) {
            try {
                int valor = Integer.parseInt(texto(rotulo));
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException erro) {
                // Repete a leitura quando a entrada não é um inteiro.
            }
            System.out.println("Informe um inteiro positivo.");
        }
    }

    private String texto(String rotulo) {
        while (true) {
            System.out.print(rotulo + ": ");
            String valor = entrada.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Preenchimento obrigatório.");
        }
    }

    private static class Chave implements Entidade {
        private int id;

        Chave(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }
}
