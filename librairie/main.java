package librairie;

public class Main {

    public static void main(String[] args) {

        Librairie librairie = new Librairie();

        Produit livre = new Livre(1, "Clean Code", 29.99, 5, "Robert Martin", "978-0-13-110362-7", 464);
        Produit ebook = new LivreElectronique(2, "Design Patterns (eBook)", 14.99, 100, "PDF", 15.5);
        Produit audio = new Audiobook(3, "The Pragmatic Programmer (Audio)", 19.99, 25, 487, "John Doe");

        librairie.ajouterProduit(livre);
        librairie.ajouterProduit(ebook);
        librairie.ajouterProduit(audio);

        librairie.afficherCatalogue();

        librairie.afficherProduitParIndex(0);

        librairie.effectuerAchat(0, 2);

        librairie.afficherCatalogue();

        librairie.effectuerAchat(0, 100);
    }
}
