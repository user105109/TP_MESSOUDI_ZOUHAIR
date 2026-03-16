public class Point {
    public char pointNom;
    public double pointAbscisse;

    //pour initialiser mais avec des valeurs
    public Point(char nom, double abscisse) {
        this.pointNom = nom;
        this.pointAbscisse = abscisse;
    }

    //afficher dakchi
    public String afficher() {
        return "Le nom de ce point est: " + this.pointNom + " et son abscisse est: " + this.pointAbscisse;
    }
    //translater le point initial
    public void translation(double valeurTransaltion) {
        this.pointAbscisse += valeurTransaltion;
    }
}
