package com.example.tic_ipg204.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.db.DBHelper;

import java.util.Calendar;

public class AddEditTaskActivity extends AppCompatActivity {

    EditText edtTitle, edtDesc, edtDue;
    RadioGroup rgPriority;
    Button btnSave, btnDelete;
    DBHelper db;
    int taskId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        edtTitle = findViewById(R.id.edtTaskTitle);
        edtDesc = findViewById(R.id.edtTaskDesc);
        edtDue = findViewById(R.id.edtTaskDue);
        rgPriority = findViewById(R.id.rgPriority);
        btnSave = findViewById(R.id.btnSaveTask);
        btnDelete = findViewById(R.id.btnDeleteTask);

        db = new DBHelper(this);

        edtDue.setOnClickListener(v -> {
            final Calendar c = Calendar.getInstance();
            int y = c.get(Calendar.YEAR);
            int m = c.get(Calendar.MONTH);
            int d = c.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dp = new DatePickerDialog(AddEditTaskActivity.this, (view, year, month, dayOfMonth) -> {
                String date = String.format("%04d-%02d-%02d", year, month+1, dayOfMonth);
                edtDue.setText(date);
            }, y, m, d);
            dp.show();
        });

        if (getIntent() != null && getIntent().hasExtra("taskId")) {
            taskId = getIntent().getIntExtra("taskId", -1);
            edtTitle.setText(getIntent().getStringExtra("title"));
            edtDesc.setText(getIntent().getStringExtra("desc"));
            edtDue.setText(getIntent().getStringExtra("due"));
            int p = getIntent().getIntExtra("priority",1);
            if (p==3) rgPriority.check(R.id.rbUrgent);
            else if (p==2) rgPriority.check(R.id.rbImportant);
            else rgPriority.check(R.id.rbNormal);
            btnDelete.setVisibility(View.VISIBLE);
        } else {
            btnDelete.setVisibility(View.GONE);
        }

        btnSave.setOnClickListener(v -> {
            String title = edtTitle.getText().toString().trim();
            String desc = edtDesc.getText().toString().trim();
            String due = edtDue.getText().toString().trim();
            int pr = 1;
            int id = rgPriority.getCheckedRadioButtonId();
            if (id == R.id.rbImportant) pr = 2;
            else if (id == R.id.rbUrgent) pr = 3;

            if (title.isEmpty()) {
                Toast.makeText(AddEditTaskActivity.this, getString(R.string.enter_title), Toast.LENGTH_SHORT).show();
                return;
            }

            if (taskId == -1) {
                db.insertTask(title, desc, pr, due);
                Toast.makeText(this, getString(R.string.task_added), Toast.LENGTH_SHORT).show();
            } else {
                db.updateTask(taskId, title, desc, pr, due, 0);
                Toast.makeText(this, getString(R.string.task_updated), Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            if (taskId != -1) {
                db.deleteTask(taskId);
                Toast.makeText(this, getString(R.string.task_deleted), Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
