package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    //  les donnees mta3 l'expert (n7tajouhom zeda fel boutons)
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //  njibou les donnees elli b3athhom MainActivity
        Intent intent = getIntent();
        nom = intent.getStringExtra("BZ_EXPERT_NOM");
        specialite = intent.getStringExtra("BZ_EXPERT_SPECIALITE");
        tarif = intent.getDoubleExtra("BZ_EXPERT_TARIF", 0);
        telephone = intent.getStringExtra("BZ_EXPERT_TEL");
        email = intent.getStringExtra("BZ_EXPERT_EMAIL");
        latitude = intent.getDoubleExtra("BZ_EXPERT_LAT", 0);
        longitude = intent.getDoubleExtra("BZ_EXPERT_LNG", 0);
        boolean disponible = intent.getBooleanExtra("BZ_EXPERT_DISPO", false);
        int icone = intent.getIntExtra("BZ_EXPERT_ICONE", 0);
        int position = intent.getIntExtra("BZ_EXPERT_POSITION", 0);
        int total = intent.getIntExtra("BZ_EXPERT_TOTAL", 0);

        //  nrabtou les vues
        TextView txtRang = findViewById(R.id.txtRang);
        ImageView imgIcone = findViewById(R.id.imgIcone);
        TextView txtNom = findViewById(R.id.txtNom);
        TextView txtSpecialite = findViewById(R.id.txtSpecialite);
        TextView txtDispo = findViewById(R.id.txtDispo);
        TextView txtTarif = findViewById(R.id.txtTarif);
        TextView txtTel = findViewById(R.id.txtTel);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtCoord = findViewById(R.id.txtCoord);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        //  n3abbiw el profil (position + 1 khater el position tabda men 0)
        txtRang.setText("Intervenant n°" + (position + 1) + " sur " + total);
        imgIcone.setImageResource(icone);
        txtNom.setText(nom);
        txtSpecialite.setText(specialite);
        txtTarif.setText(String.format("Tarif : %.0f DT/h", tarif));
        txtTel.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);
        txtCoord.setText("Position GPS : " + latitude + ", " + longitude);

        //  el disponibilite : akhdher walla a7mar
        if (disponible) {
            txtDispo.setText("Disponible");
            txtDispo.setTextColor(Color.parseColor("#4CAF50"));
        } else {
            txtDispo.setText("Indisponible");
            txtDispo.setTextColor(Color.parseColor("#F44336"));
        }

        //  nrabtou kol bouton b el action mte3ou
        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    //  Appeler : n7ellou el composeur b el numero 7adher
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancerIntent(intent, "Impossible d'appeler : aucune application de téléphone installée");
    }

    //  Localiser : n7ellou el carte 3la les coordonnees GPS
    private void localiser() {
        Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntent(intent, "Impossible de localiser : aucune application de cartographie installée");
    }

    //  Demander un devis : n7ellou el email b destinataire, objet w message 7adhrin
    private void demanderDevis() {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);

        // el message fih esm w specialite l'expert, w yekmel b el signature
        String message = "Bonjour " + nom + ",\n\n"
                + "Je souhaite obtenir un devis pour une intervention de " + specialite + ".\n"
                + "Merci de me communiquer vos disponibilités et vos tarifs.\n\n"
                + "Cordialement,\n"
                + "Maissa Benzaied";
        intent.putExtra(Intent.EXTRA_TEXT, message);

        lancerIntent(intent, "Impossible d'envoyer la demande : aucune application de messagerie installée");
    }

    //  9bal kol startActivity, nthabtou elli fama application tnajem ta3mel l'action
    private void lancerIntent(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            //  ken ma famech, nwarriw Toast lel user
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}