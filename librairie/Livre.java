package librairie;

public class Livre extends Produit {

    private String auteur;
    private String isbn;
    private int nombrePages;

    public Livre(int id, String titre, double prix, int stock, String auteur, String isbn, int nombrePages) {
        super(id, titre, prix, stock);
        this.auteur = auteur;
        this.isbn = isbn;
        this.nombrePages = nombrePages;
    }

    @Override
    public void afficherDetails() {
        System.out.println(" LIVRE");
        System.out.println("Titre: " + titre);
        System.out.println("Auteur: " + auteur);
        System.out.println("ISBN: " + isbn);
        System.out.println("Pages: " + nombrePages);
        System.out.println("Prix: " + prix + "€");
        System.out.println("Stock: " + stock);
    }
}
