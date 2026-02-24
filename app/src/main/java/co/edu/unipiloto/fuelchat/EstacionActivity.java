package co.edu.unipiloto.fuelchat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

public class EstacionActivity extends AppCompatActivity {

    private TextView textHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estacion);

        textHistorial = findViewById(R.id.textHistorial);
        actualizarHistorial();
    }

    public void responderCliente(View view) {

        ChatManager.historial.add("Estación: Precio actual $14.200. Combustible disponible.");
        actualizarHistorial();
    }

    public void irDistribuidor(View view) {

        Intent intent = new Intent(this, DistribuidorActivity.class);
        startActivity(intent);
    }

    private void actualizarHistorial() {
        textHistorial.setText(TextUtils.join("\n", ChatManager.historial));
    }
}