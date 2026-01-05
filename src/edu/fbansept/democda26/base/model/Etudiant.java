package edu.fbansept.democda26.base.model;

public class Etudiant extends Personne {

    public Etudiant(String nom, String prenom) {
        super( prenom, nom, 18);
    }

    private int noteGlobale;

    @Override
    public String nomComplet() {
        return "Etd." + super.nomComplet();
    }

    public int getNoteGlobale() {
        return noteGlobale;
    }

    public void setNoteGlobale(int noteGlobale) {
        this.noteGlobale = noteGlobale;
    }
}
