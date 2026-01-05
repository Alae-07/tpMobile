package com.example.tp1web;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class GetContactByIdActivity extends AppCompatActivity {

    EditText etSearchId, etNom, etPrenom, etTel, etEmail;
    Button btnSearch, btnModify, btnDelete;

    DaoContact dao;
    Contact currentContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_contact_by_id);

        dao = new DaoContact(this);

        etSearchId = findViewById(R.id.etSearchId);
        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etTel = findViewById(R.id.etTel);
        etEmail = findViewById(R.id.etEmail);

        btnSearch = findViewById(R.id.btnSearch);
        btnModify = findViewById(R.id.btnModify);
        btnDelete = findViewById(R.id.btnDelete);

        btnSearch.setOnClickListener(v -> searchContact());
        btnModify.setOnClickListener(v -> modifyContact());
        btnDelete.setOnClickListener(v -> deleteContact());
    }

    private void searchContact() {
        String idStr = etSearchId.getText().toString();
        if (idStr.isEmpty()) {
            Toast.makeText(this, "Veuillez entrer un ID", Toast.LENGTH_SHORT).show();
            return;
        }

        int id = Integer.parseInt(idStr);
        currentContact = dao.getContactById(id);

        if (currentContact != null) {
            etNom.setText(currentContact.getNomContact());
            etPrenom.setText(currentContact.getPrenomContact());
            etTel.setText(currentContact.getTelContact());
            etEmail.setText(currentContact.getEmailContact());
        } else {
            Toast.makeText(this, "Aucun contact trouvé avec cet ID", Toast.LENGTH_SHORT).show();
            clearFields();
        }
    }

    private void modifyContact() {
        if (currentContact == null) {
            Toast.makeText(this, "Recherchez d'abord un contact", Toast.LENGTH_SHORT).show();
            return;
        }

        currentContact.setNomContact(etNom.getText().toString());
        currentContact.setPrenomContact(etPrenom.getText().toString());
        currentContact.setTelContact(etTel.getText().toString());
        currentContact.setEmailContact(etEmail.getText().toString());

        dao.updateContact(currentContact); // On va ajouter cette méthode dans DaoContact
        Toast.makeText(this, "Contact modifié", Toast.LENGTH_SHORT).show();
    }

    private void deleteContact() {
        if (currentContact == null) {
            Toast.makeText(this, "Recherchez d'abord un contact", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Supprimer")
                .setMessage("Voulez-vous vraiment supprimer ce contact ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    dao.deleteContact(currentContact.getIdContact());
                    Toast.makeText(this, "Contact supprimé", Toast.LENGTH_SHORT).show();
                    clearFields();
                    currentContact = null;
                })
                .setNegativeButton("Non", null)
                .show();
    }

    private void clearFields() {
        etNom.setText("");
        etPrenom.setText("");
        etTel.setText("");
        etEmail.setText("");
    }
}
