package model;

public class Cours {

    private int id;
    private String titre;
    private String categorie;
    private int dureeHeures;

    public Cours() {}

    public Cours(int id, String titre, String categorie, int dureeHeures) {
        this.id = id;
        this.titre = titre;
        this.categorie = categorie;
        this.dureeHeures = dureeHeures;
    }
    @Override
public String toString() {
    return titre + " (" + categorie + ")";
}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public int getDureeHeures() { return dureeHeures; }
    public void setDureeHeures(int dureeHeures) { this.dureeHeures = dureeHeures; }
}