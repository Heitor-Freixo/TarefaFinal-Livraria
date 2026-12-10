package clube.modelo;

import java.time.LocalDate;

public class Encontro implements Entidade {
    private int id;
    private final LocalDate data;
    private final int livroId;
    private final int mediadorId;

    public Encontro(int id, LocalDate data, int livroId, int mediadorId) {
        this.id = id;
        this.data = data;
        this.livroId = livroId;
        this.mediadorId = mediadorId;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public int getLivroId() {
        return livroId;
    }

    public int getMediadorId() {
        return mediadorId;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + data + " | Livro #" + livroId + " | Mediador #" + mediadorId;
    }
}
