package com.example.tic_ipg204.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView; // <--- استيراد صحيح هنا
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.adapters.TaskAdapter;
import com.example.tic_ipg204.db.DBHelper;
import com.example.tic_ipg204.models.TaskModel;

import java.util.ArrayList;

public class TaskListActivity extends AppCompatActivity {

    DBHelper db;
    RecyclerView recycler;
    TaskAdapter adapter;
    ArrayList<TaskModel> taskList;
    SearchView searchView; // نوع AppCompat
    ImageButton btnAddTask, btnNotes, btnReports;
    TextView txtEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        db = new DBHelper(this);
        recycler = findViewById(R.id.recyclerTasks);
        searchView = findViewById(R.id.searchTasks); // safe cast because import matches widget
        btnAddTask = findViewById(R.id.btnAddTask);
        btnNotes = findViewById(R.id.btnNotes);
        btnReports = findViewById(R.id.btnReports);
        txtEmpty = findViewById(R.id.txtEmpty);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        // init adapter immediately to avoid NPEs
        adapter = new TaskAdapter(this, new ArrayList<>());
        recycler.setAdapter(adapter);

        loadTasks();

        btnAddTask.setOnClickListener(v -> startActivity(new Intent(TaskListActivity.this, AddEditTaskActivity.class)));
        btnNotes.setOnClickListener(v -> startActivity(new Intent(TaskListActivity.this, NoteListActivity.class)));
        btnReports.setOnClickListener(v -> startActivity(new Intent(TaskListActivity.this, ReportsMenuActivity.class)));

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (adapter == null) return true;
                if (newText.trim().isEmpty()) {
                    loadTasks();
                } else {
                    taskList = db.searchTasks(newText);
                    adapter.updateList(taskList);
                    txtEmpty.setVisibility((taskList == null || taskList.isEmpty()) ? View.VISIBLE : View.GONE);
                }
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }

    private void loadTasks() {
        taskList = db.getAllTasks();
        if (taskList == null) taskList = new ArrayList<>();
        adapter.updateList(taskList);
        txtEmpty.setVisibility(taskList.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
