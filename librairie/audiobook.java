package librairie;

public class Audiobook extends Produit {

    private int dureeMinutes;
    private String narrateur;

    public Audiobook(int id, String titre, double prix, int stock, int dureeMinutes, String narrateur) {
        super(id, titre, prix, stock);
        this.dureeMinutes = dureeMinutes;
        this.narrateur = narrateur;
    }

    @Override
    public void afficherDetails() {
        System.out.println("AUDIOBOOK");
        System.out.println("Titre: " + titre);
        System.out.println("Narrateur: " + narrateur);
        System.out.println("Durée: " + dureeMinutes + " minutes");
        System.out.println("Prix: " + prix + "€");
        System.out.println("Stock: " + stock);
    }
}
