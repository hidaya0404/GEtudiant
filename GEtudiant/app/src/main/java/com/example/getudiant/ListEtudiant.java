package com.example.getudiant;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.View;

import com.android.volley.*;
import com.android.volley.toolbox.*;
import com.example.getudiant.adapter.EtudiantAdapter;
import com.example.getudiant.beans.Etudiant;
import com.google.gson.*;

import org.json.JSONObject;
import java.util.*;

public class ListEtudiant extends AppCompatActivity {

    RecyclerView recycler;
    TextView tvCount;
    LinearLayout emptyView;
    List<Etudiant> list = new ArrayList<>();
    EtudiantAdapter adapter;

    String URL = "http://10.0.2.2/app/ws/loadEtudiant.php";

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_list_etudiant);

        recycler = findViewById(R.id.recycler);
        tvCount   = findViewById(R.id.tvCount);    // ✅ AJOUTER
        emptyView = findViewById(R.id.emptyView);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        adapter = new EtudiantAdapter(list, this);
        recycler.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData(); // 🔥 REFRESH AUTO
    }

    private void loadData() {
        StringRequest req = new StringRequest(Request.Method.GET, URL,
                response -> {
                    try {
                        JSONObject obj = new JSONObject(response);
                        Gson gson = new Gson();

                        Etudiant[] arr = gson.fromJson(
                                obj.getJSONArray("data").toString(),
                                Etudiant[].class
                        );

                        list.clear();
                        list.addAll(Arrays.asList(arr));

                        adapter.notifyDataSetChanged();

                        tvCount.setText(String.valueOf(list.size()));

                        if (list.isEmpty()) {
                            recycler.setVisibility(View.GONE);
                            emptyView.setVisibility(View.VISIBLE);
                        } else {
                            recycler.setVisibility(View.VISIBLE);
                            emptyView.setVisibility(View.GONE);
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> error.printStackTrace()
        );

        Volley.newRequestQueue(this).add(req);
    }
}
