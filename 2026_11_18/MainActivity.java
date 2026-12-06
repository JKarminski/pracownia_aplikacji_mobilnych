package egzamin.inf04.a2026_11_18;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.security.SecureRandom;

public class MainActivity extends AppCompatActivity {

    String MaleLitery = "abcdefghijklmnopqrstuvwxyz";
    String DuzeLitery = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    String Cyfry = "0123456789";
    String Specjalne = "!@#$%^&*()_+-=";
    String HasloStr;



    private String GenerujHaslo(int Dlugosc, boolean CzyDuze, boolean CzyCyfry, boolean CzyZnaki)
    {
        StringBuilder PulaZnakow = new StringBuilder(MaleLitery);
        if (CzyDuze) PulaZnakow.append(DuzeLitery);
        if (CzyCyfry) PulaZnakow.append(Cyfry);
        if (CzyZnaki) PulaZnakow.append(Specjalne);

        SecureRandom Random = new SecureRandom();
        StringBuilder Haslo = new StringBuilder();

        for (int i = 0; i < Dlugosc; ++i){
            Haslo.append(PulaZnakow.charAt(Random.nextInt(PulaZnakow.length())));
        }
        return Haslo.toString();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button GenerujHasloBtn = findViewById(R.id.GenerujHasloBtn);
        Button ZatwierdzBtn = findViewById(R.id.ZatwierdzBtn);
        EditText ImieET = findViewById(R.id.ImieET);
        EditText NazwiskoET = findViewById(R.id.NazwiskoET);
        EditText IleZnakowET = findViewById(R.id.IleZnakowET);
        Spinner StanowiskoSpn = findViewById(R.id.StanowiskoSpn);
        CheckBox WielkoscLiterCB = findViewById(R.id.WielkoscLiterCB);
        CheckBox CyfryCB = findViewById(R.id.CyfryCB);
        CheckBox ZnakiSpecjalneCB = findViewById(R.id.ZnakiSpecjalneCB);
        TextView WynikHaslaTV = findViewById(R.id.WynikHaslaTV);

        GenerujHasloBtn.setOnClickListener(v -> {
            int IleZnakowInt = 0;
            if(!IleZnakowET.getText().toString().trim().isEmpty()) {
                IleZnakowInt = Integer.parseInt(IleZnakowET.getText().toString());
            }
            HasloStr = GenerujHaslo(
                    IleZnakowInt,
                    WielkoscLiterCB.isChecked(),
                    CyfryCB.isChecked(),
                    ZnakiSpecjalneCB.isChecked()
            );
            WynikHaslaTV.setText(HasloStr);
        });

        ZatwierdzBtn.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Dane: "
                    + ImieET.getText().toString() + " "
                    + NazwiskoET.getText().toString() + " "
                    + StanowiskoSpn.getSelectedItem().toString() + " "
                    + HasloStr + " ",
                    Toast.LENGTH_SHORT).show();
        });

    }
}
