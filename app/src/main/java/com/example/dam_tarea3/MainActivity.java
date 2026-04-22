package com.example.dam_tarea3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtCliente, edtDni;
    RadioButton rbtnDuo, rbtnTrio, rbtnCamaras, rbtnRobos, rbtnAIncendio, rbtnCercos;
    TextView tvCostoServicio, tvCostoInstalacion, tvDescuento, tvTotalPagar;
    Button btnCalcular, btnImprimir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtCliente = findViewById(R.id.edtCliente);
        edtDni = findViewById(R.id.edtDni);
        rbtnDuo = findViewById(R.id.rbtnDuo);
        rbtnTrio = findViewById(R.id.rbtnTrio);
        rbtnCamaras = findViewById(R.id.rbtnCamaras);
        rbtnRobos = findViewById(R.id.rbtnRobos);
        rbtnAIncendio = findViewById(R.id.rbtnAIncendio);
        rbtnCercos = findViewById(R.id.rbtnCercos);
        tvCostoServicio = findViewById(R.id.tvCostoServicio);
        tvCostoInstalacion = findViewById(R.id.tvCostoInstalacion);
        tvDescuento = findViewById(R.id.tvDescuento);
        tvTotalPagar = findViewById(R.id.tvTotalPagar);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnImprimir = findViewById(R.id.btnImprimir);

        btnCalcular.setOnClickListener(v -> {

            double costoServicio = 0;
            double costoInstalacion = 0;
            double porcentaje = 0;

            if (!(rbtnDuo.isChecked() || rbtnTrio.isChecked() || rbtnCamaras.isChecked()
                    || rbtnRobos.isChecked() || rbtnAIncendio.isChecked() || rbtnCercos.isChecked())) {
                Toast.makeText(this, "Seleccione un servicio", Toast.LENGTH_SHORT).show();
                return;
            }

            calcularYMostrar();
        });

        btnImprimir.setOnClickListener(v -> {
            if(edtCliente.getText().toString().equals("") || edtDni.getText().toString().equals("")){
                Toast.makeText(this, "Ingrese su nombre y DNI", Toast.LENGTH_SHORT).show();
            } else if(!dniValido(edtDni.getText().toString())){
                Toast.makeText(this, "DNI inválido (debe tener 8 dígitos)", Toast.LENGTH_SHORT).show();
            } else if(!(rbtnDuo.isChecked() || rbtnTrio.isChecked() || rbtnCamaras.isChecked()
                    || rbtnRobos.isChecked() || rbtnAIncendio.isChecked() || rbtnCercos.isChecked())) {
                Toast.makeText(this, "Seleccione un servicio", Toast.LENGTH_SHORT).show();
            } else{
                calcularYMostrar();

                String cliente = edtCliente.getText().toString();
                String dni = edtDni.getText().toString();
                String servicio;

                if (rbtnDuo.isChecked()) {
                    servicio = "Dúo - Cámaras de Seguridad y Alarmas contra Robos";

                } else if (rbtnTrio.isChecked()) {
                    servicio = "Trio - Cámaras de Seguridad - Alarmas contra Robos - Alarmas contra Incendio";

                } else if (rbtnCamaras.isChecked()) {
                    servicio = "Solo Cámaras de Seguridad";

                } else if (rbtnRobos.isChecked()) {
                    servicio = "Solo Alarmas contra Robos";

                } else if (rbtnAIncendio.isChecked()) {
                    servicio = "Solo Alarmas contra Incendio";

                } else {
                    servicio = "Solo Cercos Eléctricos";
                }

                String costoServicio = tvCostoServicio.getText().toString();
                String costoInstalacion = tvCostoInstalacion.getText().toString();
                String descuento = tvDescuento.getText().toString();
                String totalPagar = tvTotalPagar.getText().toString();

                Intent intent = new Intent(MainActivity.this, ResumenActivity.class);
                intent.putExtra("cliente", cliente);
                intent.putExtra("dni", dni);
                intent.putExtra("servicio", servicio);
                intent.putExtra("costoServicio", costoServicio);
                intent.putExtra("costoInstalacion", costoInstalacion);
                intent.putExtra("descuento", descuento);
                intent.putExtra("totalPagar", totalPagar);

                startActivity(intent);
            }
        });
    }

    private boolean dniValido(String dni) {
        return dni.matches("\\d{8}");
    }

    private void calcularYMostrar() {

        double costoServicio = 0;
        double costoInstalacion = 0;
        double porcentaje = 0;

        if (rbtnDuo.isChecked()) {
            costoServicio = 119.30;
            costoInstalacion = 37.00;
            porcentaje = 0.07;

        } else if (rbtnTrio.isChecked()) {
            costoServicio = 169.80;
            costoInstalacion = 65.00;
            porcentaje = 0.12;

        } else if (rbtnCamaras.isChecked()) {
            costoServicio = 59.50;
            costoInstalacion = 21.00;
            porcentaje = 0.04;

        } else if (rbtnRobos.isChecked()) {
            costoServicio = 49.20;
            costoInstalacion = 17.00;
            porcentaje = 0.04;

        } else if (rbtnAIncendio.isChecked()) {
            costoServicio = 42.30;
            costoInstalacion = 15.00;
            porcentaje = 0.04;

        } else {
            costoServicio = 125.70;
            costoInstalacion = 35.00;
            porcentaje = 0.05;
        }

        double subtotal = costoServicio + costoInstalacion;
        double descuento = subtotal * porcentaje;
        double total = subtotal - descuento;

        tvCostoServicio.setText(String.format("S/. %.2f", costoServicio));
        tvCostoInstalacion.setText(String.format("S/. %.2f", costoInstalacion));
        tvDescuento.setText(String.format("S/. %.2f", descuento));
        tvTotalPagar.setText(String.format("S/. %.2f", total));
    }
}