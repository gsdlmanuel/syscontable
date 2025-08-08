package com.example.syscontable;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText editTextName;
    private EditText editTextPhone;
    private Button buttonSave;
    private Button buttonSendEmail; // New button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextName = findViewById(R.id.editTextName);
        editTextPhone = findViewById(R.id.editTextPhone);
        buttonSave = findViewById(R.id.buttonSave);
        buttonSendEmail = findViewById(R.id.buttonSendEmail); // Get reference

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextName.getText().toString();
                String phone = editTextPhone.getText().toString();

                if (name.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
                } else {
                    // Here you would call StorageManager.saveData(...)
                    String message = "Nombre: " + name + ", Teléfono: " + phone;
                    Toast.makeText(MainActivity.this, "Datos guardados: " + message, Toast.LENGTH_LONG).show();
                }
            }
        });

        // Listener for the new button
        buttonSendEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendEmail();
            }
        });
    }

    private void sendEmail() {
        String name = editTextName.getText().toString();
        String phone = editTextPhone.getText().toString();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(MainActivity.this, "Por favor, ingrese su nombre y teléfono antes de enviar.", Toast.LENGTH_SHORT).show();
            return;
        }

        String recipient = "gsdlmanuel@gmail.com";
        String subject = "Datos Contables - " + name;
        String body = "Nombre del usuario: " + name + "\n" +
                      "Teléfono: " + phone + "\n\n" +
                      "// Aquí se adjuntarían los datos contables (ej. el contenido del JSON).";

        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("text/plain");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{recipient});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, body);

        try {
            startActivity(Intent.createChooser(emailIntent, "Enviar correo usando..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(MainActivity.this, "No hay clientes de correo instalados.", Toast.LENGTH_SHORT).show();
        }
    }
}
