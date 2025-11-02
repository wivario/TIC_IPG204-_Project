package com.example.tic_ipg204.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.db.DBHelper;

public class AddEditNoteActivity extends AppCompatActivity {

    EditText edtText, edtTag;
    Button btnSave, btnDelete;
    DBHelper db;
    int noteId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_note);

        edtText = findViewById(R.id.edtNoteText);
        edtTag = findViewById(R.id.edtNoteTag);
        btnSave = findViewById(R.id.btnSaveNote);
        btnDelete = findViewById(R.id.btnDeleteNote);

        db = new DBHelper(this);

        if (getIntent() != null && getIntent().hasExtra("noteId")) {
            noteId = getIntent().getIntExtra("noteId", -1);
            edtText.setText(getIntent().getStringExtra("text"));
            edtTag.setText(getIntent().getStringExtra("tag"));
            btnDelete.setVisibility(View.VISIBLE);
        } else btnDelete.setVisibility(View.GONE);

        btnSave.setOnClickListener(v -> {
            String text = edtText.getText().toString().trim();
            String tag = edtTag.getText().toString().trim();
            if (text.isEmpty()) {
                Toast.makeText(this, getString(R.string.enter_note_text), Toast.LENGTH_SHORT).show();
                return;
            }
            if (noteId == -1) {
                db.insertNote(text, tag.isEmpty() ? "normal" : tag);
                Toast.makeText(this, getString(R.string.note_added), Toast.LENGTH_SHORT).show();
            } else {
                db.updateNote(noteId, text, tag);
                Toast.makeText(this, getString(R.string.note_updated), Toast.LENGTH_SHORT).show();
            }
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            if (noteId != -1) {
                db.deleteNote(noteId);
                Toast.makeText(this, getString(R.string.note_deleted), Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
