package com.example.rbim;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.example.rbim.database.AppDatabase;
import com.example.rbim.database.Household;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);
        executorService = Executors.newSingleThreadExecutor();

        testInsert();
    }

    private void testInsert() {

        executorService.execute(() -> {

            Household household = new Household(
                    "HH-001",
                    "Juan Dela Cruz",
                    "Purok 1",
                    "Barangay San Isidro",
                    "Quezon City"
            );

            db.householdDao().insert(household);

            Log.d("RBIM_TEST", "Household Inserted Successfully");
        });
    }
}
