package librairie;

public class Produit {

    protected int id;
    protected String titre;
    protected double prix;
    protected int stock;

    public Produit(int id, String titre, double prix, int stock) {
        this.id = id;
        this.titre = titre;
        this.prix = prix;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public double getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void afficherDetails() {
        System.out.println("Produit : " + titre + " | Prix : " + prix + "€ | Stock : " + stock);
    }

    public boolean acheter(int quantite) {
        if (quantite <= stock) {
            stock -= quantite;
            return true;
        }
        return false;
    }

    public void reapprovisionner(int quantite) {
        stock += quantite;
    }
}
