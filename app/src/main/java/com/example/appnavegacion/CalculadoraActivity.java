package com.example.appnavegacion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalculadoraActivity extends AppCompatActivity {

    EditText edtPrecio, edtCantidad, edtDescuento;
    TextView txtResultado;
    Button btnCalcular, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculadora_activity);

        edtPrecio = findViewById(R.id.edtPrecio);
        edtCantidad = findViewById(R.id.edtCantidad);
        edtDescuento = findViewById(R.id.edtDescuento);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnVolver = findViewById(R.id.btnVolver);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Validaciones
                if (edtPrecio.getText().toString().isEmpty() ||
                        edtCantidad.getText().toString().isEmpty()) {
                    Toast.makeText(CalculadoraActivity.this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                double precio = Double.parseDouble(edtPrecio.getText().toString());
                int cantidad = Integer.parseInt(edtCantidad.getText().toString());
                int descuento = edtDescuento.getText().toString().isEmpty()
                        ? 0
                        : Integer.parseInt(edtDescuento.getText().toString());

                // Calculo total sin descuento
                double total = precio * cantidad;

                // Aplicar descuento (si hay)
                if (descuento > 0) {
                    total = total - (total * descuento / 100.0);
                }

                txtResultado.setText("Total: $" + String.format("%.2f", total));
            }
        });

        // BOTÓN VOLVER A MAINACTIVITY
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent volver = new Intent(CalculadoraActivity.this, MainActivity.class);
                startActivity(volver);
                finish();
            }
        });
    }
}
