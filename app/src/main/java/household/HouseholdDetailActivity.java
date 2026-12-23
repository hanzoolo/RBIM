package household;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rbim.R;
import com.example.rbim.database.AppDatabase;
import com.example.rbim.database.Household;

public class HouseholdDetailActivity extends AppCompatActivity {

    private TextView textPurok, textBarangay, textMunicipality;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_household_detail);

        textPurok = findViewById(R.id.textDetailPurok);
        textBarangay = findViewById(R.id.textDetailBarangay);
        textMunicipality = findViewById(R.id.textDetailMunicipality);

        database = AppDatabase.getInstance(this);

        int householdId = getIntent().getIntExtra("household_id", -1);

        Toast.makeText(this, "ID: " + householdId, Toast.LENGTH_SHORT).show();

        if (householdId != -1) {
            loadHousehold(householdId);
        }
    }

    private void loadHousehold(int id) {
        new Thread(() -> {
            Household household =
                    database.householdDao().getHouseholdById(id);

            runOnUiThread(() -> {
                if (household != null) {
                    textPurok.setText(household.getPurok());
                    textBarangay.setText(household.getBarangay());
                    textMunicipality.setText(household.getMunicipality());
                }
            });
        }).start();
    }
}