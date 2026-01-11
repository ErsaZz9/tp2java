package librairie;

public class LivreElectronique extends Produit {

    private String format;
    private double tailleFileMo;

    public LivreElectronique(int id, String titre, double prix, int stock, String format, double tailleFileMo) {
        super(id, titre, prix, stock);
        this.format = format;
        this.tailleFileMo = tailleFileMo;
    }

    @Override
    public void afficherDetails() {
        System.out.println("LIVRE ÉLECTRONIQUE");
        System.out.println("Titre: " + titre);
        System.out.println("Format: " + format);
        System.out.println("Taille: " + tailleFileMo + " Mo");
        System.out.println("Prix: " + prix + "€");
        System.out.println("Stock: " + stock);
    }
}
