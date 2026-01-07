package com.imane.can2025app;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // MODIFICATION 1 : On remplace EditText par Spinner pour les équipes et le stade
    Spinner spin1, spin2, spinStadium;
    EditText etDate;
    Button btnAdd, btnUpdate, btnDelete; // Ajout du btnDelete
    ListView lv;
    DatabaseHelper db;
    ArrayAdapter<Match> adapter;
    int selectedMatchId = -1;

    // Données pour les listes (Vous pouvez les modifier ici)
    String[] nations = {"Maroc", "Sénégal", "Égypte", "Côte d'Ivoire", "Algérie", "Nigeria", "Tunisie","Allmand"};
    String[] stades = {"Stade Mohammed V", "Stade Moulay Abdallah", "Stade Adrar", "Stade de Tanger"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //cacher la Barre d'Action
        if (getSupportActionBar() != null) { getSupportActionBar().hide(); }
        setContentView(R.layout.activity_main);

        // MODIFICATION 2 : Initialisation avec les IDs du nouveau XML (Spinners)
        spin1 = findViewById(R.id.spinnerTeam1);
        spin2 = findViewById(R.id.spinnerTeam2);
        etDate = findViewById(R.id.editDate);
        spinStadium = findViewById(R.id.spinnerStadium);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete); // Initialisation du bouton supprimer
        lv = findViewById(R.id.listViewMatches);
        db = new DatabaseHelper(this);

        // CONFIGURATION DES LISTES (SPINNERS)
        ArrayAdapter<String> adapterNations = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, nations);
        spin1.setAdapter(adapterNations);
        spin2.setAdapter(adapterNations);

        ArrayAdapter<String> adapterStades = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, stades);
        spinStadium.setAdapter(adapterStades);

        // CONFIGURATION DU CALENDRIER
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> {
                etDate.setText(day + "/" + (month + 1) + "/" + year);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        refreshList();

        // 2. LOGIQUE AJOUTER (On récupère la sélection du Spinner)
        btnAdd.setOnClickListener(v -> {
            String t1 = spin1.getSelectedItem().toString();
            String t2 = spin2.getSelectedItem().toString();
            String st = spinStadium.getSelectedItem().toString();

            boolean isInserted = db.addMatch(t1, t2, etDate.getText().toString(), st);
            if (isInserted) {
                Toast.makeText(this, "Match Ajouté!", Toast.LENGTH_SHORT).show();
                refreshList();
                clearInputs();
            }
        });
        btnDelete.setOnClickListener(v -> {
            if (selectedMatchId != -1) {
                db.deleteMatch(selectedMatchId); // La suppression SQL se fait ici
                refreshList(); // <--- TRÈS IMPORTANT : recharge les données pour mettre à jour l'écran
                clearInputs();
                selectedMatchId = -1;
                Toast.makeText(this, "Match Supprimé", Toast.LENGTH_SHORT).show();
            }
        });
        // 3. LOGIQUE SELECTION (Quand on clique sur la liste, on remplit les champs)
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Match selected = (Match) parent.getItemAtPosition(position);
            selectedMatchId = selected.getId();

            // Sélectionner automatiquement les bonnes valeurs dans les Spinners
            spin1.setSelection(getIndex(spin1, selected.getTeam1()));
            spin2.setSelection(getIndex(spin2, selected.getTeam2()));
            spinStadium.setSelection(getIndex(spinStadium, selected.getStadium()));
            etDate.setText(selected.getDate());
        });

        // 4. LOGIQUE MODIFIER
        btnUpdate.setOnClickListener(v -> {
            if (selectedMatchId == -1) {
                Toast.makeText(this, "Sélectionnez un match", Toast.LENGTH_SHORT).show();
                return;
            }
            db.updateMatch(selectedMatchId, spin1.getSelectedItem().toString(),
                    spin2.getSelectedItem().toString(), etDate.getText().toString(),
                    spinStadium.getSelectedItem().toString());
            refreshList();
            clearInputs();
            selectedMatchId = -1;
        });

        // 5. LOGIQUE SUPPRIMER (Modification majeure : action sur le bouton)

    }

    private void refreshList() {
        List<Match> allMatches = db.getAllMatches();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, allMatches);
        lv.setAdapter(adapter);
    }

    private void clearInputs() {
        etDate.setText("");
        spin1.setSelection(0);
        spin2.setSelection(0);
        spinStadium.setSelection(0);
    }

    // Petite fonction utilitaire pour retrouver la position d'un texte dans un Spinner
    private int getIndex(Spinner spinner, String myString) {
        for (int i=0; i<spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)) {
                return i;
            }
        }
        return 0;
    }
}