package com.example.dam_tarea3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResumenActivity extends AppCompatActivity {

    TextView tvCliente, tvDni, tvServicio, tvCostoServicio, tvCostoInstalacion, tvDescuento, tvTotalPagar;
    Button btnVolver;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen);

        tvCliente = findViewById(R.id.tvCliente);
        tvDni = findViewById(R.id.tvDni);
        tvServicio = findViewById(R.id.tvServicio);
        tvCostoServicio = findViewById(R.id.tvCostoServicio);
        tvCostoInstalacion = findViewById(R.id.tvCostoInstalacion);
        tvDescuento = findViewById(R.id.tvDescuento);
        tvTotalPagar = findViewById(R.id.tvTotalPagar);
        btnVolver = findViewById(R.id.btnVolver);

        String cliente = "Cliente: " + getIntent().getStringExtra("cliente");
        String dni = "DNI: " + getIntent().getStringExtra("dni");
        String servicio = "Servicio: " + getIntent().getStringExtra("servicio");
        String costoServicio = "Costo del Servicio: " + getIntent().getStringExtra("costoServicio");
        String costoInstalacion = "Costo de Instalación: " + getIntent().getStringExtra("costoInstalacion");
        String descuento = "Descuento: " + getIntent().getStringExtra("descuento");
        String totalPagar = "Total a Pagar: " + getIntent().getStringExtra("totalPagar");

        tvCliente.setText(cliente);
        tvDni.setText(dni);
        tvServicio.setText(servicio);
        tvCostoServicio.setText(costoServicio);
        tvCostoInstalacion.setText(costoInstalacion);
        tvDescuento.setText(descuento);
        tvTotalPagar.setText(totalPagar);

        btnVolver.setOnClickListener(v -> {
            finish();
        });
    }
}
