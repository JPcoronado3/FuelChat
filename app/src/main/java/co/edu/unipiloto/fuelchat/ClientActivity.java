package co.edu.unipiloto.fuelchat;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class ClientActivity extends AppCompatActivity {

    private TextView textHistorial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client);

        textHistorial = findViewById(R.id.textHistorial);
        actualizarHistorial();
    }

    public void enviarMensaje(View view) {

        EditText editMensaje = findViewById(R.id.editMensaje);
        String mensaje = editMensaje.getText().toString();

        if (!mensaje.isEmpty()) {
            ChatManager.historial.add("Cliente: " + mensaje);
            editMensaje.setText("");
        }

        actualizarHistorial();

        Intent intent = new Intent(this, EstacionActivity.class);
        startActivity(intent);
    }

    private void actualizarHistorial() {
        textHistorial.setText(TextUtils.join("\n", ChatManager.historial));
    }
}