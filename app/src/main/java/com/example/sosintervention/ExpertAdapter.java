package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

// 1. adapter mta3na, yorith men ArrayAdapter bech ywarri les experts fel ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 2. el constructeur : n3addiw el context w liste mta3 les experts
    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    // 3. nsan3ou w n3abbiw kol ligne fel liste
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {

        // 3.1 ken el ligne mawjouda n3awdou nesta3mlouha, sinon nsan3ouha men item_expert
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 3.2 njibou l'expert mta3 el position hethi
        Expert expert = getItem(position);

        // 3.3 nrabtou les elements mta3 el interface
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        View viewPastille = convertView.findViewById(R.id.viewPastille);

        // 3.4 n3abbiw les donnees
        imgIcone.setImageResource(expert.getIconeResId());
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(String.format("%.0f DT/h", expert.getTarifHoraire()));

        // 3.5 el pastille : khadhra ken disponible, 7amra ken le
        if (expert.isEstDisponible()) {
            viewPastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            viewPastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // 4. el regle : ken mouch disponible w tarif akther men 50 DT
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            // 4.1 el fond yweli gris fat7
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            // 4.2 el tarif bel a7mar w barre
            txtTarif.setTextColor(Color.RED);
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 4.3 nraj3ou el style normal (lazem khater les lignes yet3awdou yesta3mlouhom)
            convertView.setBackgroundColor(Color.TRANSPARENT);
            txtTarif.setTextColor(txtSpecialite.getCurrentTextColor());
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}