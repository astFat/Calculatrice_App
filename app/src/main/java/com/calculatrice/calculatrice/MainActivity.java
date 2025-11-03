package com.calculatrice.calculatrice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des composants de l'interface
    private EditText ecran;
    private Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    private Button btnPlus, btnMoins, btnMult, btnDiv, btnEgal, btnClear, btnPoint;

    // Variables pour la logique de calcul
    private double chiffre1 = 0;
    private String operateur = "";
    private boolean clicOperateur = false;
    private boolean update = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation de l'écran
        ecran = findViewById(R.id.ecran);

        // Initialisation des boutons numériques
        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);

        // Initialisation des boutons opérateurs
        btnPlus = findViewById(R.id.btnPlus);
        btnMoins = findViewById(R.id.btnMoins);
        btnMult = findViewById(R.id.btnMult);
        btnDiv = findViewById(R.id.btnDiv);
        btnEgal = findViewById(R.id.btnEgal);
        btnClear = findViewById(R.id.btnClear);
        btnPoint = findViewById(R.id.btnPoint);

        // Attribution des écouteurs d'événements pour les boutons numériques
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("0");
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("1");
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("2");
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("3");
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("4");
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("5");
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("6");
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("7");
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("8");
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chiffresClick("9");
            }
        });

        // Écouteur pour le bouton point décimal
        btnPoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(update){
                    ecran.setText("0.");
                    update = false;
                } else {
                    if(!ecran.getText().toString().contains(".")){
                        ecran.setText(ecran.getText() + ".");
                    }
                }
            }
        });

        // Écouteurs pour les boutons opérateurs
        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                plusClick();
            }
        });

        btnMoins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                moinsClick();
            }
        });

        btnMult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                multClick();
            }
        });

        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                divClick();
            }
        });

        // Écouteur pour le bouton égal
        btnEgal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcul();
                operateur = "";
                clicOperateur = false;
                update = true;
            }
        });

        // Écouteur pour le bouton Clear
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ecran.setText("0");
                chiffre1 = 0;
                operateur = "";
                clicOperateur = false;
                update = false;
            }
        });
    }

    // Méthode pour gérer les clics sur les chiffres
    private void chiffresClick(String chiffre){
        if(update){
            ecran.setText(chiffre);
            update = false;
        } else {
            if(ecran.getText().toString().equals("0")){
                ecran.setText(chiffre);
            } else {
                ecran.setText(ecran.getText() + chiffre);
            }
        }
    }

    // Méthode pour l'opération addition
    public void plusClick(){
        if(clicOperateur){
            calcul();
            ecran.setText(String.valueOf(chiffre1));
        } else {
            chiffre1 = Double.valueOf(ecran.getText().toString()).doubleValue();
            clicOperateur = true;
        }
        operateur = "+";
        update = true;
    }

    // Méthode pour l'opération soustraction
    public void moinsClick(){
        if(clicOperateur){
            calcul();
            ecran.setText(String.valueOf(chiffre1));
        } else {
            chiffre1 = Double.valueOf(ecran.getText().toString()).doubleValue();
            clicOperateur = true;
        }
        operateur = "-";
        update = true;
    }

    // Méthode pour l'opération multiplication
    public void multClick(){
        if(clicOperateur){
            calcul();
            ecran.setText(String.valueOf(chiffre1));
        } else {
            chiffre1 = Double.valueOf(ecran.getText().toString()).doubleValue();
            clicOperateur = true;
        }
        operateur = "*";
        update = true;
    }

    // Méthode pour l'opération division
    public void divClick(){
        if(clicOperateur){
            calcul();
            ecran.setText(String.valueOf(chiffre1));
        } else {
            chiffre1 = Double.valueOf(ecran.getText().toString()).doubleValue();
            clicOperateur = true;
        }
        operateur = "/";
        update = true;
    }

    // Méthode qui effectue le calcul selon l'opérateur
    private void calcul() {
        if (operateur.equals("+")) {
            chiffre1 = chiffre1 + Double.valueOf(ecran.getText().toString()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if (operateur.equals("-")) {
            chiffre1 = chiffre1 - Double.valueOf(ecran.getText().toString()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if (operateur.equals("*")) {
            chiffre1 = chiffre1 * Double.valueOf(ecran.getText().toString()).doubleValue();
            ecran.setText(String.valueOf(chiffre1));
        }
        if (operateur.equals("/")) {
            try {
                double diviseur = Double.valueOf(ecran.getText().toString()).doubleValue();
                if (diviseur == 0) {
                    ecran.setText("Erreur");
                    chiffre1 = 0;
                } else {
                    chiffre1 = chiffre1 / diviseur;
                    ecran.setText(String.valueOf(chiffre1));
                }
            } catch (ArithmeticException e) {
                ecran.setText("Erreur");
                chiffre1 = 0;
            }
        }
    }
}
