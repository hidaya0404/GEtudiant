package com.example.getudiant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.*;
import com.android.volley.toolbox.*;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.HashMap;
import java.util.Map;

public class AddEtudiant extends AppCompatActivity {

    EditText nom, prenom;
    Spinner ville;

    RadioGroup sexe;
    Button btnAdd, btnList;

    String URL = "http://10.0.2.2/app/ws/createEtudiant.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_etudiant);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        ville = findViewById(R.id.ville);
        sexe = findViewById(R.id.sexe);
        btnAdd = findViewById(R.id.btnAdd);
        btnList = findViewById(R.id.btnList);

        String[] villes = {"Marrakech", "Casablanca", "Rabat", "Tanger"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                villes
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        ville.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> ajouterEtudiant());

        btnList.setOnClickListener(v ->
                startActivity(new Intent(this, ListEtudiant.class))
        );
    }

    private void ajouterEtudiant() {


        if (nom.getText().toString().isEmpty() ||
                prenom.getText().toString().isEmpty()) {

            Toast.makeText(this, "Remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }


        int selectedId = sexe.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Choisir le sexe", Toast.LENGTH_SHORT).show();
            return;
        }


        if (ville.getSelectedItem() == null) {
            Toast.makeText(this, "Choisir une ville", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest req = new StringRequest(Request.Method.POST, URL,
                response -> {
                    Toast.makeText(this, "Ajout OK", Toast.LENGTH_SHORT).show();


                    nom.setText("");
                    prenom.setText("");
                    sexe.clearCheck();

                },
                error -> Toast.makeText(this, "Erreur : " + error.toString(), Toast.LENGTH_SHORT).show()) {

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> p = new HashMap<>();

                p.put("nom", nom.getText().toString());
                p.put("prenom", prenom.getText().toString());
                p.put("ville", ville.getSelectedItem().toString());

                RadioButton rb = findViewById(selectedId);
                p.put("sexe", rb.getText().toString());

                return p;
            }
        };

        Volley.newRequestQueue(this).add(req);
    }
}