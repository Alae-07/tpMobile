package com.example.tp1web;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class Activity4 extends AppCompatActivity {

    ListView listView;
    GridView GV;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity4);

        listView = findViewById(R.id.listView);
        GV = findViewById(R.id.gridView);

        String[] personnes = {
                "alae eddine zaki",
                "green ghost 2007",
                "OCK 1923",
                "wa9tach tzmetti",
                "jak choum",
                "labess slip",
                "labess short",
                "labess sendala",
                "sta katchob",
                "yasser zaki",
                "mohammed rida",
                "sta katchob",
                "green ghost 2007",
                "OCK 1923",
                "ha9 mcha",

        };

        // Adapter ListView
        ArrayAdapter<String> adapterList =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        personnes);
        listView.setAdapter(adapterList);

        // Adapter GridView avec CheckBox
        ArrayAdapter<String> adapterGrid =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_multiple_choice);
        for (String p : personnes) {
            adapterGrid.add(p);
        }
        GV.setAdapter(adapterGrid);

        // single selection avec checkboxes
        GV.setChoiceMode(GridView.CHOICE_MODE_SINGLE);

        GV.setOnItemClickListener((parent, view, position, id) -> {
            // uncheck kul item 9bal ma nchecki jdida
            for (int i = 0; i < parent.getChildCount(); i++) {
                if (i != position) {
                    GV.setItemChecked(i, false);
                }
            }
            // checkbox dyal item li selectioniti tcheck automatically
            GV.setItemChecked(position, true);
        });
    }
}