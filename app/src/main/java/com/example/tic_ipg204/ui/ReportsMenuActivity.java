package com.example.tic_ipg204.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tic_ipg204.R;

public class ReportsMenuActivity extends AppCompatActivity {

    Button btnUrgentNotes, btnCompletedTasks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports_menu);

        btnUrgentNotes = findViewById(R.id.btnUrgentNotes);
        btnCompletedTasks = findViewById(R.id.btnCompletedTasks);

        btnUrgentNotes.setOnClickListener(v -> startActivity(new Intent(ReportsMenuActivity.this, ReportUrgentNotesActivity.class)));
        btnCompletedTasks.setOnClickListener(v -> startActivity(new Intent(ReportsMenuActivity.this, ReportCompletedTasksActivity.class)));
    }
}
