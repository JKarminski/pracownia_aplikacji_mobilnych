package egzamin.inf04.a2026_25_11;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Button SprawdzCeneBtn = findViewById(R.id.SprawdzCeneBtn);
        ImageView RodzajPrzesylkiIV = findViewById(R.id.RodzajPrzesylkiIV);

        RadioButton PocztkowkaRB = findViewById(R.id.PocztowkaRB);
        RadioButton ListRB = findViewById(R.id.ListRB);
        RadioButton PaczkaRB = findViewById(R.id.PaczkaRB);
        TextView CenaTV = findViewById(R.id.CenaTV);


        SprawdzCeneBtn.setOnClickListener(v -> {
            if (PocztkowkaRB.isChecked()) {
                RodzajPrzesylkiIV.setImageResource(R.drawable.pocztowka);
                CenaTV.setText("Cena: 1zl");
            } else if (ListRB.isChecked()) {
                RodzajPrzesylkiIV.setImageResource(R.drawable.list);
                CenaTV.setText("Cena: 1.5 zl");
            } else if (PaczkaRB.isChecked()) {
                RodzajPrzesylkiIV.setImageResource(R.drawable.paczka);
                CenaTV.setText("Cena: 10zl");
            } else {
                RodzajPrzesylkiIV.setImageDrawable(null);
            }

        });

        Button ZatwierdzBtn = findViewById(R.id.ZatwierdzBtn);

        EditText KodPocztowyET = findViewById(R.id.KodPocztowyET);

        ZatwierdzBtn.setOnClickListener(v-> {
            int KodPocztowyInt;
            try {
                KodPocztowyInt = Integer.parseInt(KodPocztowyET.getText().toString());
            } catch (Exception e) {
                KodPocztowyInt = -1;
            }
            if (KodPocztowyET.getText().toString().length() != 5){
                Toast.makeText(MainActivity.this, "Nieprawidłowa liczba cyfr w kodzie pocztowym", Toast.LENGTH_SHORT).show();
            } else if (KodPocztowyInt == -1) {
                Toast.makeText(MainActivity.this, "Kod pocztowy powinien się składać z samych cyfr", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this, "Dane przesyłki zostały wprowadzone", Toast.LENGTH_SHORT).show();
            }
        });

    }
}