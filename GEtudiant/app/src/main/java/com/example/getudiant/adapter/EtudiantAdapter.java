package com.example.getudiant.adapter;


import android.content.Context;
import android.view.*;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.getudiant.R;
import com.example.getudiant.beans.Etudiant;
import java.util.List;

public class EtudiantAdapter extends RecyclerView.Adapter<EtudiantAdapter.Holder> {

    List<Etudiant> list;
    Context c;

    public EtudiantAdapter(List<Etudiant> list, Context c) {
        this.list = list;
        this.c = c;
    }

    public class Holder extends RecyclerView.ViewHolder {
        TextView nom, prenom, ville, sexe;

        public Holder(View v) {
            super(v);
            nom = v.findViewById(R.id.nom);
            prenom = v.findViewById(R.id.prenom);
            ville = v.findViewById(R.id.ville);
            sexe = v.findViewById(R.id.sexe);
        }
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup p, int v) {
        View view = LayoutInflater.from(c).inflate(R.layout.item_etudiant, p, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(Holder h, int i) {
        Etudiant e = list.get(i);
        h.nom.setText(e.getNom());
        h.prenom.setText(e.getPrenom());
        h.ville.setText(e.getVille());
        h.sexe.setText(e.getSexe());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
