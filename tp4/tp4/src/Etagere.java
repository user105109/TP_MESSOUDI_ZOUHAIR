import java.util.Objects;

public class Etagere {
    public int nombreLivresMax;
    public int nombreActuel = 0;
    public Livre[] etagere;

    public Etagere(int nombreLivresMax) {
        this.nombreLivresMax = nombreLivresMax;
        this.etagere = new Livre[nombreLivresMax];
    }

    public int getNombreLivresMax() {
        return this.nombreLivresMax;
    }

    public int getNombreActuelleLivres() {
        return this.nombreActuel;
    }

    public void ajouter(Livre livre) throws Exception {
        if (this.nombreActuel == this.nombreLivresMax) {
            throw new Exception("L'etagere est deja plein!");
        } else {
            this.etagere[nombreActuel] = livre;
            this.nombreActuel++;
        }
    }

    public Livre getLivreByPosition(int pos) {
        if (pos < 1 || pos > this.nombreActuel) return null;
        return this.etagere[pos - 1];
    }

    public int getLivreByTitreEtAueur(String titre, String auteur) {
        for (int i = 0; i < this.nombreActuel; i++) {
            if ((Objects.equals(this.etagere[i].getTitre(), titre)) && (Objects.equals(this.etagere[i].getAuteur(), auteur))) {
                return i + 1;
            }
        };
        return 0;
    }

    public void supprimeLivre(int pos) {
        if (pos < 1 || pos > this.nombreActuel) return;

        for (int i = pos - 1; i < this.nombreActuel - 1; i++) {
            etagere[i] = etagere[i + 1];
        }
        etagere[this.nombreActuel - 1] = null;
        this.nombreActuel--;
    }
}
