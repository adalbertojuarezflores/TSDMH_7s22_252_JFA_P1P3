package mx.edu.tesoem.isc.tsdmh_7s22_252_jfa_p1p3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RestaActivity extends AppCompatActivity {

    EditText edtNum1, edtNum2;
    Button btnResta;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtNum1 = findViewById(R.id.edtNum1);
        edtNum2 = findViewById(R.id.edtNum2);
        btnResta = findViewById(R.id.btnResta);
        txtResultado = findViewById(R.id.txtResultado);

        btnResta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String n1 = edtNum1.getText().toString();
                String n2 = edtNum2.getText().toString();

                if (!n1.isEmpty() && !n2.isEmpty()) {
                    int num1 = Integer.parseInt(n1);
                    int num2 = Integer.parseInt(n2);
                    int resta = num1 - num2;
                    txtResultado.setText("Resultado: " + resta);
                } else {
                    txtResultado.setText("Por favor ingresa ambos números");
                }
            }
        });
    }
}
