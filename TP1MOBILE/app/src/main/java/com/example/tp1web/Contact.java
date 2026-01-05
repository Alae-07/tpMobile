package com.example.tp1web;

public class Contact {

    private int idContact;
    private String nomContact;
    private String prenomContact;
    private String telContact;
    private String emailContact;

    public Contact() {}

    public Contact(String nom, String prenom, String tel, String email) {
        this.nomContact = nom;
        this.prenomContact = prenom;
        this.telContact = tel;
        this.emailContact = email;
    }

    public int getIdContact() { return idContact; }
    public void setIdContact(int idContact) { this.idContact = idContact; }

    public String getNomContact() { return nomContact; }
    public void setNomContact(String nomContact) { this.nomContact = nomContact; }

    public String getPrenomContact() { return prenomContact; }
    public void setPrenomContact(String prenomContact) { this.prenomContact = prenomContact; }

    public String getTelContact() { return telContact; }
    public void setTelContact(String telContact) { this.telContact = telContact; }

    public String getEmailContact() { return emailContact; }
    public void setEmailContact(String emailContact) { this.emailContact = emailContact; }
}
