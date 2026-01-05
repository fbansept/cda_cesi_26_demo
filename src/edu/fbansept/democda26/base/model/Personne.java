package edu.fbansept.democda26.base.model;

public class Personne {
    
    public static String[] civilitePossible = {"M","Me","Mlle",""};

    private String prenom;
    private String nom;
    private int age;
    private boolean majeur;

    public Personne(String prenom, String nom, int age) {
        this.setPrenom(prenom);
        this.setNom(nom);
        this.setAge(age);
    }

    public Personne() {
        this.setPrenom("Inconnu");
        this.setNom("Inconnu");
        this.setAge(18);
    }

    public String nomComplet() {
        return prenom + " " + nom;
    }

    public String nomComplet(String civilite) {
        return civilite + "." + prenom + " " + nom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
        this.majeur = age >= 18;
    }

    public boolean isMajeur() {
        return majeur;
    }

//    public void setMajeur(boolean majeur) {
//        this.majeur = majeur;
//    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom.toUpperCase();
    }
}
