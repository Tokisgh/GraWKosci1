package com.example.grawkosci;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends Activity {
    private ImageView[] kosci;
    private TextView wynikLosowania, wynikGry;
    private int suma = 0;
    private final Random random = new Random();
    private final int[] grafiki = {R.drawable.k1, R.drawable.k2,
            R.drawable.k3, R.drawable.k4, R.drawable.k5, R.drawable.k6};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        kosci = new ImageView[]{findViewById(R.id.kosc1), findViewById(R.id.kosc2),
                findViewById(R.id.kosc3), findViewById(R.id.kosc4), findViewById(R.id.kosc5)};
        wynikLosowania = findViewById(R.id.wynikLosowania);
        wynikGry = findViewById(R.id.wynikGry);
        findViewById(R.id.rzuc).setOnClickListener(v -> rzucKoscmi());
        findViewById(R.id.reset).setOnClickListener(v -> resetuj());
    }

    private void rzucKoscmi() {
        int[] liczby = new int[5];
        for (int i = 0; i < kosci.length; i++) {
            liczby[i] = random.nextInt(6) + 1;
            kosci[i].setImageResource(grafiki[liczby[i] - 1]);
        }
        int punkty = Punktacja.oblicz(liczby);
        suma += punkty;
        pokazWyniki(punkty);
    }

    private void pokazWyniki(int punkty) {
        wynikLosowania.setText("Wynik tego losowania: " + punkty);
        wynikGry.setText("Wynik gry: " + suma);
    }

    private void resetuj() {
        suma = 0;
        pokazWyniki(0);
        for (ImageView kosc : kosci) {
            kosc.setImageResource(R.drawable.question);
        }
    }
}
