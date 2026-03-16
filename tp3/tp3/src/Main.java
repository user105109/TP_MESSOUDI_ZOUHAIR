//Exercice 3 :
//Réaliser une classe Point permettant de représenter un point sur un axe. Chaque Point sera caractérisé par un nom (de type char) et une abscisse (de type double).
//On prévoira :
//        •	Un constructeur recevant en arguments le nom et l’abscisse d’un point,
//        •	une méthode affiche imprimant (en fenêtre console) le nom du point et son abscisse,
//        •	une méthode translate effectuant une translation définie par la valeur de son argument.
//
//Écrire un petit programme utilisant cette classe pour créer un point, en afficher les
//caractéristiques, le déplacer et en afficher à nouveau les caractéristiques.

public static void main(String[] args) {
    Point monPoint = new Point('x', 33.33);
    System.out.println(monPoint.afficher());

    monPoint.translation(20.2);
    System.out.println(monPoint.afficher());
}