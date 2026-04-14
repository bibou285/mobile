package imc1.calculator;


import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;


public class MainActivity extends AppCompatActivity {
    EditText taille;
    EditText poids;
    Button b;

    Button logoutBtn ;
     Button btnurg ;

    private final ActivityResultLauncher<String> requestPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {
                        if (isGranted) {
                            appelUrgence();
                        } else {
                            Toast.makeText(this,
                                    "Permission refusée, appel impossible",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
            );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //*******************************
        poids = findViewById(R.id.p);
        taille = findViewById(R.id.t);
        b = findViewById(R.id.b);
        btnurg=findViewById(R.id.urg);
        logoutBtn = findViewById(R.id.logout);

        TextView resultat;
        resultat = findViewById(R.id.res);
        b.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if (taille.getText().length() > 0 && poids.getText().length() > 0) {
                    float height = Float.parseFloat(taille.getText().toString());
                    float weight = Float.parseFloat(poids.getText().toString());
                    float imc = calculateIMC(weight, height);
                    ImageView image = findViewById(R.id.imgg);

                    if (imc < 16) {
                        resultat.setText("Votre IMC est :" + imc + " Vous etes trop maigre ");
                        image.setImageResource(R.drawable.underweight);
                        btnurg.setVisibility(View.VISIBLE);

                    } else if (imc < 18.5) {
                        resultat.setText("Votre IMC est :" + imc + " Vous etes maigre ");
                        image.setImageResource(R.drawable.underweight);
                        btnurg.setVisibility(View.VISIBLE);


                    } else if (imc < 25) {
                        resultat.setText("Votre IMC est :" + imc + " Vous etes normal ");
                        image.setImageResource(R.drawable.normale);


                    } else if (imc < 30) {
                        resultat.setText("Votre IMC est :" + imc + "Vous etes Gros (se) ");
                        image.setImageResource(R.drawable.obesity);
                        btnurg.setVisibility(View.VISIBLE);



                    } else {
                        resultat.setText("Votre IMC est :" + imc + " Vous etes obèse ");
                        image.setImageResource(R.drawable.obesity);
                        btnurg.setVisibility(View.VISIBLE);



                    }
                }
            }

            float calculateIMC(float weight, float height) {
                height = (height / 100);
                return weight / (height * height);

            }


        });
        logoutBtn.setOnClickListener(v -> {

            Toast.makeText(MainActivity.this,
                    "Déconnexion réussie",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(MainActivity.this, Authentification.class);
            startActivity(intent);

            finish();
        });
    }

    private void appelUrgence() {
        String numero = "190";
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + numero));

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED) {
            startActivity(intent);
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CALL_PHONE);
        }
    }


}




