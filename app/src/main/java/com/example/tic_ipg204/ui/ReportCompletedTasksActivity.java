package com.example.tic_ipg204.ui;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.adapters.TaskAdapter;
import com.example.tic_ipg204.db.DBHelper;
import com.example.tic_ipg204.models.TaskModel;

import java.util.ArrayList;

public class ReportCompletedTasksActivity extends AppCompatActivity {

    RecyclerView recycler;
    DBHelper db;
    TaskAdapter adapter;
    ArrayList<TaskModel> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_completed);

        recycler = findViewById(R.id.recyclerReportCompleted);
        db = new DBHelper(this);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        list = db.getCompletedTasks();
        adapter = new TaskAdapter(this, list);
        recycler.setAdapter(adapter);
    }
}
