package com.jobmehdi.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.view.View;
import java.util.*;

public class MainActivity extends Activity {
    EditText entreprise, poste;
    TextView liste;
    ArrayList<String> data = new ArrayList<>();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout lay = new LinearLayout(this);
        lay.setOrientation(LinearLayout.VERTICAL);
        lay.setPadding(40, 40, 40, 40);

        TextView titre = new TextView(this);
        titre.setText("JOBMEHDI - Sidi Mammed");
        titre.setTextSize(24);
        lay.addView(titre);

        entreprise = new EditText(this);
        entreprise.setHint("Entreprise - ex: 【entity-Radisson¦canonical_name=Radisson】");
        lay.addView(entreprise);

        poste = new EditText(this);
        poste.setHint("Poste - ex: Serveur");
        lay.addView(poste);

        Button btn = new Button(this);
        btn.setText("ENREGISTRER - Ca reste");
        lay.addView(btn);

        liste = new TextView(this);
        liste.setText("Mes candidatures : 0");
        liste.setTextSize(18);
        lay.addView(liste);

        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String e = entreprise.getText().toString().trim();
                String p = poste.getText().toString().trim();
                if (e.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Ecris le nom de l'entreprise", Toast.LENGTH_SHORT).show();
                    return;
                }
                data.add(e + " - " + p);
                liste.setText("Mes candidatures : " + data.size() + "\n" + String.join("\n", data));
                Toast.makeText(MainActivity.this, "Enregistre ! Ca marche", Toast.LENGTH_SHORT).show();
                entreprise.setText("");
                poste.setText("");
            }
        });

        setContentView(lay);
    }
}
