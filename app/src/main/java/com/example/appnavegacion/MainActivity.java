package com.example.appnavegacion;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnFirstActivity, btnSecondActivity, btnThirdActivity, btnQuarterActivity, btnCalculadoraActivity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias de botones
        btnFirstActivity = findViewById(R.id.FirstActivity);
        btnSecondActivity = findViewById(R.id.SecondActivity);
        btnThirdActivity = findViewById(R.id.ThirdActivity);
        btnQuarterActivity = findViewById(R.id.QuarterActivity);
        btnCalculadoraActivity = findViewById(R.id.calculadora_activity);


        // Ir a FirstActivity
        btnFirstActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FirstActivity.class);
                startActivity(intent);
            }
        });

        // Ir a SecondActivity
        btnSecondActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
            }
        });


        // Ir a ThirdActivity
        btnThirdActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                startActivity(intent);
            }
        });
        btnQuarterActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, QuarterActivity.class);
                startActivity(intent);
            }
        });
        btnCalculadoraActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CalculadoraActivity.class);
                startActivity(intent);
            }
        });
    }
}
