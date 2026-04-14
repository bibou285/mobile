package imc1.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class Authentification extends AppCompatActivity {
    EditText login ;
    EditText password ;
    Button but ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_authentification);
        login= findViewById(R.id.L);
        password = findViewById(R.id.passw);
        but = findViewById(R.id.bu) ;
        but.setOnClickListener(v ->
        {   String user = login.getText().toString();
            String pass = password.getText().toString();
            if (user.equals("admin") && pass.equals("12345")) {
                 Intent intent = new Intent(Authentification.this, MainActivity.class);
                 startActivity(intent);
                 finish();
            } else { 
                Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show(); }
    });
}




}