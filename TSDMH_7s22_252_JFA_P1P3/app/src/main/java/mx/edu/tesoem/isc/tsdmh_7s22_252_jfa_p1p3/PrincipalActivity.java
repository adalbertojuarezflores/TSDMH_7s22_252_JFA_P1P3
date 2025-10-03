package mx.edu.tesoem.isc.tsdmh_7s22_252_jfa_p1p3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void clickbtnsuma(View v){
        Intent intent = new Intent(this, SumaActivity.class);
        startActivity(intent);
    }
    public void eventoclick(View v){
        if (v.getId() == R.id.btnsuma){
            Intent intent = new Intent(this, SumaActivity.class);
            startActivity(intent);
        }
        if (v.getId()==R.id.btnresta){
            Intent intent = new Intent(this, RestaActivity.class);
            startActivity(intent);
        } if (v.getId() == R.id.btndiv){
            Intent intent = new Intent(this, DivisionActivity.class);
            startActivity(intent);
        } if (v.getId()==R.id.btnmul){
            Intent intent = new Intent(this, MultiplicacionActivity.class);
            startActivity(intent);
        }
    }
}