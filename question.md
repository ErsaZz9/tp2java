Pourquoi utiliser l’héritage plutôt que trois classes indépendantes ?
Réponse : parce que les produits partagents des propriétés et des méthodes commune du coup l'héritage il permet d'éviter la duplication de codes, de faciliter les mises a jours du programmes et de regrouper les comportements commune aux produits

Qu’est-ce que le polymorphisme ? Donnez un exemple.
Réponse : le polymorphisme permet de manipuler des objets de types différents avec une même référence par exemple avec une variable comme "produit" elle pourra contenir un livre ou un livre-audio et utiliser "afficherDetails() qui éxecutera la bonne version du code selon l'objet.

Pourquoi peut-on ajouter différents produits dans List<Produit> 
Réponse : Parce que "livre","livrelectornique" et "livre-audio" herient de "produit" qui utilise le polymorphisme 

Quel code s’exécute dans la boucle for-each ? Pourquoi ?
Reponse : 
for (produit p : produits){
    p.afficherDetails();
}
parce pour livre "afficherdetails()" va donner livre
pour livreelectronique "afficherdetails()" va donner livreelectronique
etc..