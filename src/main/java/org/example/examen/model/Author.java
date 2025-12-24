package org.example.examen.model;

public class Author {

    private int authorId;
    private String fullName;
    private String country;

    // Constructor gol (OBLIGATORIU pentru DAO / JavaFX)
    public Author() {
    }

    // Constructor cu parametri
    public Author(int authorId, String fullName, String country) {
        this.authorId = authorId;
        this.fullName = fullName;
        this.country = country;
    }

    public Author(String fullName, String country) {
        this.fullName = fullName;
        this.country = country;
    }

    // Getters & Setters
    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Pentru ComboBox / debugging
    @Override
    public String toString() {
        return fullName;
    }
}
