package clases;

public class Llibre {

    private int idLlibre;
    private String titol;
    private String isbn;
    private int anyPublicacio;
    private boolean disponible;
    private String autor;

    public Llibre(int idLlibre, String titol, String isbn,
                  int anyPublicacio, boolean disponible, String autor) {

        this.idLlibre = idLlibre;
        this.titol = titol;
        this.isbn = isbn;
        this.anyPublicacio = anyPublicacio;
        this.disponible = disponible;
        this.autor = autor;
    }

    public int getIdLlibre() {
        return idLlibre;
    }

    public String getTitol() {
        return titol;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getAnyPublicacio() {
        return anyPublicacio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {

        return "ID: " + idLlibre +
                " | Titol: " + titol +
                " | ISBN: " + isbn +
                " | Any: " + anyPublicacio +
                " | Autor: " + autor +
                " | Disponible: " + (disponible ? "Si" : "No");
    }
}