package com.example.tp1web;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddContactActivity extends AppCompatActivity {

    EditText etNom, etPrenom, etTel, etEmail;
    Button btnSave, btnCancel;
    DaoContact dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etTel = findViewById(R.id.etTel);
        etEmail = findViewById(R.id.etEmail);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        dao = new DaoContact(this);

        // SAVE
        btnSave.setOnClickListener(v -> {

            if(etNom.getText().toString().isEmpty() ||
                    etPrenom.getText().toString().isEmpty()){
                Toast.makeText(this, "Veuillez remplir les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            Contact ct = new Contact(
                    etNom.getText().toString(),
                    etPrenom.getText().toString(),
                    etTel.getText().toString(),
                    etEmail.getText().toString()
            );

            dao.addContact(ct);

            Toast.makeText(this, "Ajout avec succès ✅", Toast.LENGTH_SHORT).show();
            clearFields();
        });

        // CANCEL
        btnCancel.setOnClickListener(v -> clearFields());
    }

    private void clearFields() {
        etNom.setText("");
        etPrenom.setText("");
        etTel.setText("");
        etEmail.setText("");
    }
}
