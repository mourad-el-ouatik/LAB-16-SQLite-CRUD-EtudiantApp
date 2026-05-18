package com.example.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.app.classes.Etudiant;
import com.example.app.services.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private EditText nom, prenom, id;
    private Button add, rechercher, supprimer;
    private TextView res;

    private EtudiantService es;

    void clear() {
        nom.setText("");
        prenom.setText("");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        es = new EtudiantService(this);

        // Seed initial data
        es.create(new Etudiant("ALAMI", "ALI"));
        es.create(new Etudiant("RAMI", "AMAL"));
        es.create(new Etudiant("SAFI", "MHMED"));
        es.create(new Etudiant("SELAOUI", "REDA"));
        es.create(new Etudiant("ALAMI", "WAFA"));
        es.create(new Etudiant("EL OUATIK", "Mourad"));


        // Log initial list
        for (Etudiant e : es.findAll()) {
            Log.d(String.valueOf(e.getId()), e.getNom() + " " + e.getPrenom());
        }

        // Bind views
        nom        = findViewById(R.id.nom);
        prenom     = findViewById(R.id.prenom);
        add        = findViewById(R.id.bn);
        id         = findViewById(R.id.id);
        rechercher = findViewById(R.id.load);
        supprimer  = findViewById(R.id.delete);
        res        = findViewById(R.id.res);

        // Add student
        add.setOnClickListener(v -> {
            es.create(new Etudiant(nom.getText().toString(), prenom.getText().toString()));
            clear();
            for (Etudiant e : es.findAll()) {
                Log.d(String.valueOf(e.getId()), e.getNom() + " " + e.getPrenom());
            }
            Toast.makeText(this, "Étudiant ajouté", Toast.LENGTH_SHORT).show();
        });

        // Search student by ID
        rechercher.setOnClickListener(v -> {
            String txt = id.getText().toString().trim();
            if (txt.isEmpty()) {
                res.setText("");
                Toast.makeText(this, "Saisir un id", Toast.LENGTH_SHORT).show();
                return;
            }
            Etudiant e = es.findById(Integer.parseInt(txt));
            if (e == null) {
                res.setText("");
                Toast.makeText(this, "Étudiant introuvable", Toast.LENGTH_SHORT).show();
                return;
            }
            res.setText(e.getNom() + " " + e.getPrenom());
        });

        // Delete student by ID
        supprimer.setOnClickListener(v -> {
            String txt = id.getText().toString().trim();
            if (txt.isEmpty()) {
                Toast.makeText(this, "Saisir un id", Toast.LENGTH_SHORT).show();
                return;
            }
            Etudiant e = es.findById(Integer.parseInt(txt));
            if (e == null) {
                Toast.makeText(this, "Aucun étudiant à supprimer", Toast.LENGTH_SHORT).show();
                return;
            }
            es.delete(e);
            res.setText("");
            Toast.makeText(this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
        });
    }
}