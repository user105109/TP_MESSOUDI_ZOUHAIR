//Exercice 4
//1.	Écrire une classe Livre avec les attributs suivants :titre, auteur, nombre de pages et prix. Cette classe contiendra deux constructeurs :
//            •	Un constructeur qui prend en paramètre le titre, l’auteur et le nombre de pages.
//            •	Un deuxième constructeur qui a un paramètre de plus qui est le prix.
//-------------------------
//2.	Des méthodes d’accès et d’altération (get et set) pour les différents attributs.
//-------------------------
//3.	Une méthode toString() qui renvoie une chaîne de caractères qui décrit le livre.
//      Si le prix d’un livre n’a pas été donné, la description du livre (toString()) devra indiquer «Prix pas encore donné ».
//-------------------------
//      Un livre peut être gratuit (0 est une valeur possible pour un prix) ;
//      la valeur -1 indiquera que le prix n’a pas encore été donné.
//      On bloque complètement les prix : un prix ne peut être donné qu’une seule fois et ne peut être modifié ensuite
//      (une tentative pour changer le prix ne fait qu’afficher un message d’erreur).
//      Vous ajouterez une variable booléenne prixFixe qui indiquera que le prix ne peut plus être modifié.
//-------------------------
//4.	Écrivez une méthode « prixFixe » qui renvoie si le prix a déjà été fixé.
//-------------------------
//5.	Écrivez une méthode « compare » pour comparer 2 livres sur leur nombre de pages.
//      Cette méthode prend un livre en paramètre, et elle renvoie 0 si les deux livres ont le même nombre de pages,
//      1 si l’instance courante (this) a plus de pages que le paramètre et -1 sinon.
//-------------------------
//6.	Créez une classe Etagere pour représenter une étagère qui peut contenir un certain nombre de livres (fixe pour chaque étagère).
//      Vous utiliserez pour cela un tableau.
//-------------------------
//7.	Le constructeur prendra en paramètre le nombre de livres que pourra contenir l’étagère.
//-------------------------
//8.	Vous ajouterez des méthodes pour :

//      a.	Donner le nombre de livres que peut contenir l’étagère, et le nombre de livres qu’elle contient.

//      b.	Ajouter des livres (« void ajouter (Livre) »). Vous ajouterez les livres « à la fin » de l’étagère.
//      Il devra être impossible d’ajouter des livres dans une étagère pleine.

//      c.	Récupérer un livre dont on donne la position sur l’étagère (le livre reste sur l’étagère,
//      on récupère simplement les informations sur le livre).
//      La méthode renverra une instance de livre. La position du premier livre d’une étagère devra être 1
//      (et pas 0, bien que le livre soit rangé dans la première position du tableau, qui est d’indice 0).
//      La signature de la méthode sera « Livre getLivre(int) ».

//      d.	Chercher sur l’étagère un livre repéré par son titre et son auteur.
//      La méthode renverra la position du livre dans l’étagère (ou 0 si le livre n’y est pas). Le profil de la méthode sera.

//      e.	Supprimer des livres.


public static void main(String[] args) {
    Livre monLivre = new Livre("To kill a mockinngbird", "Harper lee", 281, 0);
    Livre prefereLivre = new Livre("The book thief", "Markus zusask", 592);
    Livre amiLivre = new Livre("Lolita", "Vladimir Nobokov", 368, 50);
//    Livre testPrixLivre = new Livre("xxxxx", "XXXXX", 368, -22);
//    Livre testNombrePagesLivre = new Livre("yyyyy", "YYYYY", -22, 50);

    Etagere mesLivres = new Etagere(1);
    Etagere amiLivres = new Etagere(3);
    Etagere quelquesLivres = new Etagere(5);

//    System.out.println(monLivre.getTitre());
//    System.out.println(monLivre.getAuteur());
//    System.out.println(monLivre.getNombreDePages());
//    System.out.println(monLivre.getPrix());
//    System.out.println(monLivre.livreToString());
//
//    System.out.println(prefereLivre.getTitre());
//    System.out.println(prefereLivre.getAuteur());
//    System.out.println(prefereLivre.getNombreDePages());
//    System.out.println(prefereLivre.getPrix());
//    System.out.println(prefereLivre.livreToString());
//
//    System.out.println(amiLivre.getTitre());
//    System.out.println(amiLivre.getAuteur());
//    System.out.println(amiLivre.getNombreDePages());
//    System.out.println(amiLivre.getPrix());
//    System.out.println(amiLivre.livreToString());

//    monLivre.setTitre("To not kill a mockingbird");
//    monLivre.setAuteur("Ana hhh");
//    monLivre.setNombreDePages(877);
//    monLivre.setPrix(987);
//
//    amiLivre.setTitre("To not kill a mockingbird");
//    amiLivre.setAuteur("Ana hhh");
//    amiLivre.setNombreDePages(877);
//    amiLivre.setPrix(987);
//
//    prefereLivre.setTitre("To not kill a mockingbird");
//    prefereLivre.setAuteur("Ana hhh");
//    prefereLivre.setNombreDePages(877);
//    prefereLivre.setPrix(987);
//
//    System.out.println(monLivre.getTitre());
//    System.out.println(monLivre.getAuteur());
//    System.out.println(monLivre.getNombreDePages());
//    System.out.println(monLivre.getPrix());
//    System.out.println(monLivre.livreToString());
//
//    System.out.println(prefereLivre.getTitre());
//    System.out.println(prefereLivre.getAuteur());
//    System.out.println(prefereLivre.getNombreDePages());
//    System.out.println(prefereLivre.getPrix());
//    System.out.println(prefereLivre.livreToString());
//
//    System.out.println(amiLivre.getTitre());
//    System.out.println(amiLivre.getAuteur());
//    System.out.println(amiLivre.getNombreDePages());
//    System.out.println(amiLivre.getPrix());
//    System.out.println(amiLivre.livreToString());

//    System.out.println(monLivre.compare(amiLivre));
//    System.out.println(amiLivre.compare(prefereLivre));
//    System.out.println(prefereLivre.compare(monLivre));
//
//    System.out.println(amiLivre.compare(monLivre));
//    System.out.println(prefereLivre.compare(amiLivre));
//    System.out.println(monLivre.compare(prefereLivre));

//    System.out.println(mesLivres.getNombreActuelleLivres());
//    System.out.println(mesLivres.getNombreLivresMax());
//
//    System.out.println(amiLivres.getNombreActuelleLivres());
//    System.out.println(amiLivres.getNombreLivresMax());
//
//    System.out.println(quelquesLivres.getNombreActuelleLivres());
//    System.out.println(quelquesLivres.getNombreLivresMax());


}