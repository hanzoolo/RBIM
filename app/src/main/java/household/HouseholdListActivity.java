package household;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.example.rbim.R;
import com.example.rbim.database.AppDatabase;
import com.example.rbim.database.Household;

import household.HouseholdAdapter;

public class HouseholdListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private HouseholdAdapter adapter;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_household_list);

        recyclerView = findViewById(R.id.recyclerHouseholds);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new HouseholdAdapter();
        recyclerView.setAdapter(adapter);

        database = AppDatabase.getInstance(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHouseholds();
    }

    private void loadHouseholds() {
        new Thread(() -> {
            List<Household> householdList =
                    database.householdDao().getAllHouseholds();

            runOnUiThread(() -> {
                adapter.updateData(householdList);
            });
        }).start();
    }
}