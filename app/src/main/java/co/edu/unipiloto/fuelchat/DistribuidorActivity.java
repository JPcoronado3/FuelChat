package co.edu.unipiloto.fuelchat;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

public class DistribuidorActivity extends AppCompatActivity {

    private TextView textHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distribuidor);

        textHistorial = findViewById(R.id.textHistorial);
        actualizarHistorial();
    }

    public void confirmarEntrega(View view) {

        ChatManager.historial.add("Distribuidor: Pedido enviado. 10.000 galones en camino.");
        actualizarHistorial();
    }

    private void actualizarHistorial() {
        textHistorial.setText(TextUtils.join("\n", ChatManager.historial));
    }
}