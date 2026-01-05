package com.example.tp1web;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText op1, op2;
    Button btnM, btnP, btnS, btnD;
    Button btnAct2, btnAct3, btnAct4, btnAddContact, btnGetContact, btnGetAll;
    TextView txtRslt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        op1 = findViewById(R.id.op1);
        op2 = findViewById(R.id.op2);

        btnM = findViewById(R.id.btnM);
        btnP = findViewById(R.id.btnP);
        btnS = findViewById(R.id.btnS);
        btnD = findViewById(R.id.btnD);

        btnAct2 = findViewById(R.id.btnAct2);
        btnAct3 = findViewById(R.id.btnAct3);
        btnAct4 = findViewById(R.id.btnAct4);
        btnAddContact = findViewById(R.id.btnAddContact);
        btnGetContact = findViewById(R.id.btnGetContact);
        btnGetAll = findViewById(R.id.btnGetAll);

        btnGetContact.setOnClickListener(v ->
                startActivity(new Intent(this, GetContactByIdActivity.class))
        );



        btnGetAll.setOnClickListener(v ->
                startActivity(new Intent(this, GetAllContactActivity.class))
        );



        txtRslt = findViewById(R.id.rslt);

        btnM.setOnClickListener(v -> calcul('*'));
        btnP.setOnClickListener(v -> calcul('+'));
        btnS.setOnClickListener(v -> calcul('-'));
        btnD.setOnClickListener(v -> calcul('/'));

        btnAct2.setOnClickListener(v ->
                startActivity(new Intent(this, Activity2.class))
        );

        btnAct3.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity3.class);
            intent.putExtra("rslt", txtRslt.getText().toString());
            intent.putExtra("msg", "Welcome To Activity 3");
            startActivity(intent);
        });

        btnAct4.setOnClickListener(v ->
                startActivity(new Intent(this, Activity4.class))
        );

        btnAddContact.setOnClickListener(v ->
                startActivity(new Intent(this, AddContactActivity.class))
        );
    }

    @SuppressLint("SetTextI18n")
    private void calcul(char op) {
        if (op1.getText().toString().isEmpty() ||
                op2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Veuillez saisir les deux nombres", Toast.LENGTH_SHORT).show();
            return;
        }

        double n1 = Double.parseDouble(op1.getText().toString());
        double n2 = Double.parseDouble(op2.getText().toString());
        double result;

        switch (op) {
            case '+': result = n1 + n2; break;
            case '-': result = n1 - n2; break;
            case '*': result = n1 * n2; break;
            case '/':
                if (n2 == 0) {
                    txtRslt.setText("Erreur");
                    return;
                }
                result = n1 / n2;
                break;
            default: return;
        }
        txtRslt.setText(String.valueOf(result));
    }
}
