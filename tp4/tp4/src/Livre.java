public class Livre {
    private String titre;
    private String auteur;
    private int nombrePages;
    private double prix = -1;
    boolean prixFixe = false;

    public Livre(String titre,
                 String auteur,
                 int nombrePages) {
        this.titre = titre;
        this.auteur = auteur;
        if (nombrePages < 1) throw new IllegalArgumentException("Nombres de pages doit étre -logiquement- superieur a 1page");
        this.nombrePages = nombrePages;
    }

    public Livre(String titre,
                 String auteur,
                 int nombrePages,
                 int prix) {
        this.titre = titre;
        this.auteur = auteur;
        if (nombrePages < 1) throw new IllegalArgumentException("Nombres de pages doit étre -logiquement- superieur a 1page");
        this.nombrePages = nombrePages;
        if (prix < 0) throw new IllegalArgumentException("Le prix doit avoir -logiquement- une valeur positive");
        prixFixe = true;
        this.prix = prix;
    }
    // GETTERRSSSS !
    public String getTitre() {
        return this.titre;
    }

    public String getAuteur() {
        return this.auteur;
    }

    public int getNombreDePages() {
        return this.nombrePages;
    }

    public double getPrix() {
        return this.prix;
    }

    // SETTERRS !
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setNombreDePages(int nombreDePages) {
        this.nombrePages = nombreDePages;
    }

    public void setPrix(double nouvelPrix) {
        if (prixFixe) {
            throw new IllegalArgumentException("Le prix peut etre modifie qu'une seul fois");
        } else {
            if (nouvelPrix < 0) throw new IllegalArgumentException("Prix non valide monsieuuur, svp le prix doit etre positif");
            this.prix = nouvelPrix;
            prixFixe = true;
        }
    }

    @Override
    public String toString() {
        String description = "Ce livre est nommé: " + this.titre +
                            ". Il est écrit par: " + this.auteur +
                            ". Ce livre est composé de: " + this.nombrePages + " de pages";
        if (this.prix == -1) {
            description += " .Prix pas encore donné" + System.lineSeparator() + "=====================================";
        } else {
            description += " .Il  coûte: " + this.prix + "DH" + System.lineSeparator() + "=====================================";;
        }

        return description;
    }

    public boolean prixFixe() {
        return prixFixe;

    }

    public int compare(Livre livre) {
//       return Integer.compare(this.nombrePages, livre.nombrePages);

        if (this.nombrePages > livre.nombrePages) {
            return 1;
        } else if (this.nombrePages < livre.nombrePages) {
            return -1;
        } else {
            return 0;
        }
    }

}
