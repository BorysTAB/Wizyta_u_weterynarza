package com.example.wizyta_u_weterynarza;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText imieNazwisko;
    private EditText celWizyty;
    private EditText czas;
    String[] zwierzeta = {"Pies","Kot","Świnka morska"};
    String elementWybrany;
    private ListView listaZwierzat;
    private SeekBar zaznaczWiek;
    private Button przyciskOK;
    private TextView tekst;
    int wiek;
    private TextView wiekZwierzecia;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imieNazwisko = findViewById(R.id.imieNazwiskoWlasciciela);
        celWizyty = findViewById(R.id.celWizyty);
        czas = findViewById(R.id.czas);
        listaZwierzat = findViewById(R.id.listaZwierzat);
        zaznaczWiek = findViewById(R.id.zaznaczWiekZwierzecia);
        wiekZwierzecia = findViewById(R.id.wiekZwierzecia);
        przyciskOK = findViewById(R.id.przyciskOK);
        tekst = findViewById(R.id.tekst);
        inicjalizacjaListy();

        listaZwierzat.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> myAdapter, View myView, int myItemInt, long mylng) {
                elementWybrany = (String) listaZwierzat.getItemAtPosition(myItemInt);
                if(elementWybrany.equals("Pies")) {
                    zaznaczWiek.setMax(18);
                }
                else if(elementWybrany.equals("Kot")) {
                    zaznaczWiek.setMax(20);
                }
                else if(elementWybrany.equals("Świnka morska")) {
                    zaznaczWiek.setMax(9);
                }
             }

        });

        zaznaczWiek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                wiek = progress;
                wiekZwierzecia.setText("Ile ma lat? " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

    }
    private void inicjalizacjaListy() {
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(
                this, android.R.layout.simple_list_item_1, zwierzeta);
                listaZwierzat.setAdapter(arrayAdapter);
    }

    public void wyswietlTekst(View view) {
        String imie = imieNazwisko.getText().toString();
        String cel = celWizyty.getText().toString();
        String godzina = czas.getText().toString();
        tekst.setText(imie + ", " + elementWybrany + ", " + wiek + ", " + cel + ", " + godzina);
    }
}