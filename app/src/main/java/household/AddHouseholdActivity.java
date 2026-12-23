package household;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rbim.R;
import com.example.rbim.database.AppDatabase;
import com.example.rbim.database.Household;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddHouseholdActivity extends AppCompatActivity {

    private EditText etHouseholdNumber, etHeadName, etPurok, etBarangay, etMunicipality;
    private Button btnSaveHousehold;
    private AppDatabase db;
    private ExecutorService executorService;
    private int householdId = -1;
    private Household existingHousehold;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_household);

        // Initialize database
        db = AppDatabase.getInstance(this);
        executorService = Executors.newSingleThreadExecutor();

        // Bind UI
        etHouseholdNumber = findViewById(R.id.etHouseholdNumber);
        etHeadName = findViewById(R.id.etHeadName);
        etPurok = findViewById(R.id.etPurok);
        etBarangay = findViewById(R.id.etBarangay);
        etMunicipality = findViewById(R.id.etMunicipality);
        btnSaveHousehold = findViewById(R.id.btnSaveHousehold);

        btnSaveHousehold.setOnClickListener(v -> saveHousehold());
    }

    private void saveHousehold() {

        String householdNumber = etHouseholdNumber.getText().toString().trim();
        String headName = etHeadName.getText().toString().trim();
        String purok = etPurok.getText().toString().trim();
        String barangay = etBarangay.getText().toString().trim();
        String municipality = etMunicipality.getText().toString().trim();

        if (householdNumber.isEmpty() || headName.isEmpty()) {
            Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        executorService.execute(() -> {

            Household household = new Household(
                    householdNumber,
                    headName,
                    purok,
                    barangay,
                    municipality
            );

            db.householdDao().insert(household);

            runOnUiThread(() -> {
                Toast.makeText(this, "Household Saved", Toast.LENGTH_SHORT).show();
                clearFields();
            });
        });
    }

    private void clearFields() {
        etHouseholdNumber.setText("");
        etHeadName.setText("");
        etPurok.setText("");
        etBarangay.setText("");
        etMunicipality.setText("");
    }
}
