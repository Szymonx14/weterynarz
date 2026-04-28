package com.example.weterynarz;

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

    Button btnOK;
    ListView lvGatunek;
    SeekBar sbWiek;
    EditText etWlasciciel, etCel, etGodzina;
    TextView tvWiek, tvStatus;

    String[] gatunki = {"Pies", "Kot", "Swinka morska"};
    int wybraneZwierze = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnOK = findViewById(R.id.button);
        lvGatunek = findViewById(R.id.listView);
        sbWiek = findViewById(R.id.seekBar);
        etWlasciciel = findViewById(R.id.editTextText);
        etCel = findViewById(R.id.editTextText3);
        etGodzina = findViewById(R.id.editTextTime);
        tvWiek = findViewById(R.id.textView4);
        tvStatus = findViewById(R.id.textView5);

        sbWiek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                tvWiek.setText((String.format("%d", i)));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, gatunki);
        lvGatunek.setAdapter(arrayAdapter);

        lvGatunek.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                wybraneZwierze = i;
                String animal = (String) lvGatunek.getItemAtPosition(i);
                if (animal.equals("pies")) {
                    sbWiek.setMax(18);
                } else if (animal.equals("kot")) {
                    sbWiek.setMax(20);
                } else if (animal.equals("świnka morska")) {
                    sbWiek.setMax(9);
                }
            }
        });

        btnOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                tvStatus.setText(String.format("%s, %s, %d, %s, %s",
                        etWlasciciel.getText().toString(),
                        (String) lvGatunek.getItemAtPosition(wybraneZwierze),
                        sbWiek.getProgress(),
                        etCel.getText().toString(),
                        etGodzina.getText().toString()));
            }
        });

    }
}