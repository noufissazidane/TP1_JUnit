package org.example;

import java.time.LocalDate;
import java.time.Year;
import java.util.Objects;

public class Livre {
    private String titre;
    private String auteur;
    private LocalDate datePublication; // Changement : LocalDate au lieu de int
    private String isbn;

    public Livre(String titre, String auteur, LocalDate datePublication, String isbn) {
        validerDate(datePublication);
        this.titre = titre;
        this.auteur = auteur;
        this.datePublication = datePublication;
        this.isbn = isbn;
    }

    // Question 2 & 6 : Méthode de validation avec gestion d'exception
    private void validerDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La date ne peut pas être nulle");
        }
        int annee = date.getYear();
        int anneeActuelle = Year.now().getValue();

        if (annee < 1000 || annee > anneeActuelle) {
            throw new IllegalArgumentException("La date de publication doit être comprise entre l'an 1000 et " + anneeActuelle);
        }
    }

    // Getters et Setters
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getIsbn() { return isbn; }

    public LocalDate getDatePublication() { return datePublication; }

    public void setDatePublication(LocalDate date) {
        validerDate(date);
        this.datePublication = date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Livre livre = (Livre) o;
        return Objects.equals(titre, livre.titre) &&
                Objects.equals(auteur, livre.auteur) &&
                Objects.equals(datePublication, livre.datePublication) &&
                Objects.equals(isbn, livre.isbn);
    }
}