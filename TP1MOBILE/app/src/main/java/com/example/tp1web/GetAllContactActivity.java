package com.example.tp1web;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class GetAllContactActivity extends AppCompatActivity {

    ListView lvContacts;
    DaoContact dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_all_contact);

        lvContacts = findViewById(R.id.lvContacts);
        dao = new DaoContact(this);

        List<Contact> contacts = dao.getAllContacts();
        List<String> displayList = new ArrayList<>();

        for (Contact c : contacts) {
            displayList.add(c.getNomContact() + " " + c.getPrenomContact());
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        displayList);

        lvContacts.setAdapter(adapter);
    }
}
