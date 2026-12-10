package clube.modelo;

public class Participante implements Entidade {
    private int id;
    private final String nome;

    public Participante(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + nome;
    }
}
