package com.example.mercadoserrasul;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends Activity {

    CheckBox chkSuco, chkQueijo, chkSalame, chkChocolate, chkCafe;
    Button btnTotal, btnLimpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chkSuco = findViewById(R.id.chkSuco);
        chkQueijo = findViewById(R.id.chkQueijo);
        chkSalame = findViewById(R.id.chkSalame);
        chkChocolate = findViewById(R.id.chkChocolate);
        chkCafe = findViewById(R.id.chkCafe);

        btnTotal = findViewById(R.id.btnTotal);
        btnLimpar = findViewById(R.id.btnLimpar);

        btnTotal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double total = 0;

                if (chkSuco.isChecked()) {
                    total += 12.50;
                }

                if (chkQueijo.isChecked()) {
                    total += 18.90;
                }

                if (chkSalame.isChecked()) {
                    total += 22.00;
                }

                if (chkChocolate.isChecked()) {
                    total += 14.50;
                }

                if (chkCafe.isChecked()) {
                    total += 28.00;
                }

                NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Total das compras");
                dialogo.setMessage("Valor total: " + formato.format(total));
                dialogo.setNeutralButton("OK", null);
                dialogo.show();
            }
        });

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                chkSuco.setChecked(false);
                chkQueijo.setChecked(false);
                chkSalame.setChecked(false);
                chkChocolate.setChecked(false);
                chkCafe.setChecked(false);
            }
        });
    }
}
