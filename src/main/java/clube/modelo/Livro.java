package clube.modelo;

public class Livro implements Entidade {
    private int id;
    private final String titulo;
    private final int autorId;

    public Livro(int id, String titulo, int autorId) {
        this.id = id;
        this.titulo = titulo;
        this.autorId = autorId;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAutorId() {
        return autorId;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + titulo + " | Autor #" + autorId;
    }
}
