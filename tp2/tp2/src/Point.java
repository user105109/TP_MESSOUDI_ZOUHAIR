public class Point {
    public char pointNom;
    public double pointAbscisse;

    //pour initialiser sans initialiser des valeurs
    public Point() {};

    // method specifique pour initialiser avec des valeurs apres la declaration
    public void initialiser(char nom, double abscisse) {
        this.pointNom = nom;
        this.pointAbscisse = abscisse;
    }
    //affecter des valeurs a trvers un autre point
    public void initializer(Point point) {
        this.pointNom = point.pointNom;
        this.pointAbscisse = point.pointAbscisse;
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
