package com.example.sosintervention;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    //  el liste el kemla mta3 les experts
    private ArrayList<Expert> listeComplete = new ArrayList<>();

    //  el adapter (nsan3ouh marra we7da ken)
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //  nchargiw les donnees
        chargerExperts();

        //  nrabtou el ListView w el CheckBox
        ListView listExperts = findViewById(R.id.listExperts);
        CheckBox chkDisponibles = findViewById(R.id.chkDisponibles);

        //  nsan3ou l'adapter b COPIE mta3 el liste (bech clear() ma yfasakhch listeComplete)
        adapter = new ExpertAdapter(this, new ArrayList<>(listeComplete));
        listExperts.setAdapter(adapter);

        //  ki el user ycochi walla ydecochi, nfiltriw b nafs l'adapter
        chkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrer(isChecked));
    }

    //  el filtre : nfar8ou l'adapter w n3abbiwh men jdid (bla new ExpertAdapter)
    private void filtrer(boolean seulementDisponibles) {
        //  nfar8ou el liste elli fel adapter
        adapter.clear();

        //  nzidou les experts elli lazem yetwarrew
        for (Expert expert : listeComplete) {
            if (!seulementDisponibles || expert.isEstDisponible()) {
                adapter.add(expert);
            }
        }


        adapter.notifyDataSetChanged();
    }

    //  nzidou 12 expert fel memoire ki tet7al l'application
    private void chargerExperts() {
        listeComplete.add(new Expert("Mohamed Trabelsi", "Plombier", 40, "20111222", "m.trabelsi@mail.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        listeComplete.add(new Expert("Sami Ben Ali", "Plombier", 65, "22333444", "s.benali@mail.tn", 36.8380, 10.2330, false, R.drawable.ic_plombier));
        listeComplete.add(new Expert("Karim Jaziri", "Serrurier", 35, "23444555", "k.jaziri@mail.tn", 36.8625, 10.1956, true, R.drawable.ic_serrurier));
        listeComplete.add(new Expert("Ahmed Gharbi", "Serrurier", 55, "24555666", "a.gharbi@mail.tn", 36.8782, 10.3247, false, R.drawable.ic_serrurier));
        listeComplete.add(new Expert("Nour Hammami", "Électricien", 45, "25666777", "n.hammami@mail.tn", 36.8092, 10.1342, true, R.drawable.ic_electricien));
        listeComplete.add(new Expert("Yassine Mejri", "Électricien", 30, "26777888", "y.mejri@mail.tn", 36.8101, 10.0956, false, R.drawable.ic_electricien));
        listeComplete.add(new Expert("Hichem Bouaziz", "Réparateur machine à café", 50, "27888999", "h.bouaziz@mail.tn", 36.7531, 10.2189, true, R.drawable.ic_cafe));
        listeComplete.add(new Expert("Rania Khelifi", "Réparateur machine à café", 70, "28999000", "r.khelifi@mail.tn", 36.8528, 10.3233, false, R.drawable.ic_cafe));
        listeComplete.add(new Expert("Walid Chaabane", "Réparateur Telecom", 60, "29000111", "w.chaabane@mail.tn", 36.8406, 10.1750, true, R.drawable.ic_telecom));
        listeComplete.add(new Expert("Ines Masmoudi", "Réparateur Telecom", 42, "50111222", "i.masmoudi@mail.tn", 36.8526, 10.2550, false, R.drawable.ic_telecom));
        listeComplete.add(new Expert("Fathi Ayari", "Menuisier", 38, "52222333", "f.ayari@mail.tn", 36.7700, 10.2333, true, R.drawable.ic_menuisier));
        listeComplete.add(new Expert("Slim Dridi", "Menuisier", 52, "53333444", "s.dridi@mail.tn", 36.8580, 10.1640, true, R.drawable.ic_menuisier));
    }
}