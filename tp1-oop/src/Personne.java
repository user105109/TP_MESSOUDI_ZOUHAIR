public class Personne {
    public String CIN;
    public String Nom;
    public String Prenom;
    public String Email;
    public int Age;

    public Personne(String CIN,
                   String Nom,
                   String Prenom,
                   String Email,
                   int Age) {
        this.CIN = CIN;
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.Email = Email;
        this.Age = Age;
    }

    public void afficherPersonne() {
        String display_cin = "Le CIN de cette personne est: " + this.CIN;
        String display_nom = "Le Nom de cette personne est: " + this.Nom;
        String display_prenom = "Le Prenom de cette personne est: " + this.Prenom;
        String display_email = "Le Email de cette personne est: " + this.Email;
        String display_age = "Le Age de cette personne est: " + this.Age;

        System.out.println(display_cin);
        System.out.println(display_nom);
        System.out.println(display_prenom);
        System.out.println(display_email);
        System.out.println(display_age);
    }
}