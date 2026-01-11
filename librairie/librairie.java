package librairie;

import java.util.ArrayList;
import java.util.List;

public class Librairie {

    private List<Produit> catalogue;

    public Librairie() {
        catalogue = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit) {
        catalogue.add(produit);
    }

    public void afficherCatalogue() {
        for (Produit p : catalogue) {
            p.afficherDetails();
            System.out.println();
        }
    }

    public void effectuerAchat(int indexProduit, int quantite) {
        if (indexProduit >= 0 && indexProduit < catalogue.size()) {
            Produit p = catalogue.get(indexProduit);
            if (p.acheter(quantite)) {
                System.out.println("Achat effectué avec succès");
            } else {
                System.out.println("Stock insuffisant");
            }
        } else {
            System.out.println("Produit introuvable");
        }
    }

    public void afficherProduitParIndex(int index) {
        if (index >= 0 && index < catalogue.size()) {
            catalogue.get(index).afficherDetails();
        } else {
            System.out.println("Index invalide");
        }
    }

    public int compterProduits() {
        return catalogue.size();
    }
}
