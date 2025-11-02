package com.example.tic_ipg204.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.adapters.NoteAdapter;
import com.example.tic_ipg204.db.DBHelper;
import com.example.tic_ipg204.models.NoteModel;

import java.util.ArrayList;

public class ReportUrgentNotesActivity extends AppCompatActivity {

    EditText edtStart, edtEnd;
    Button btnRun;
    RecyclerView recycler;
    DBHelper db;
    NoteAdapter adapter;
    ArrayList<NoteModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_urgent);

        edtStart = findViewById(R.id.edtStartDate);
        edtEnd = findViewById(R.id.edtEndDate);
        btnRun = findViewById(R.id.btnRunReport);
        recycler = findViewById(R.id.recyclerReportUrgent);

        db = new DBHelper(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        btnRun.setOnClickListener(v -> {
            String s = edtStart.getText().toString().trim();
            String e = edtEnd.getText().toString().trim();
            if (s.isEmpty() || e.isEmpty()) {
                Toast.makeText(this, "Enter start and end date (YYYY-MM-DD)", Toast.LENGTH_SHORT).show();
                return;
            }
            list = db.getUrgentNotesBetween(s, e);
            if (adapter == null) {
                adapter = new NoteAdapter(this, list);
                recycler.setAdapter(adapter);
            } else adapter.updateList(list);
        });
    }
}
