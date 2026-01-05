package edu.fbansept.democda26.base;

import edu.fbansept.democda26.base.model.Etudiant;
import edu.fbansept.democda26.base.model.Personne;

public class Principale {

    public static void main(String[] args) {

        Etudiant john = new Etudiant("Doe", "John");
        System.out.println(john.nomComplet());
    }

}
