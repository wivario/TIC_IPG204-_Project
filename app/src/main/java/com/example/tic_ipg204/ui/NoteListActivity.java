package com.example.tic_ipg204.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.SearchView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
//import androidx.appcompat.widget.SearchView;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.adapters.NoteAdapter;
import com.example.tic_ipg204.db.DBHelper;
import com.example.tic_ipg204.models.NoteModel;

import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {

    DBHelper db;
    RecyclerView recycler;
    NoteAdapter adapter;
    ArrayList<NoteModel> noteList;
    SearchView searchView;
    ImageButton btnAddNote;
    TextView txtEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        db = new DBHelper(this);
        recycler = findViewById(R.id.recyclerNotes);
        searchView = findViewById(R.id.searchNotes);
        btnAddNote = findViewById(R.id.btnAddNote);
        txtEmpty = findViewById(R.id.txtEmptyNotes);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        loadNotes();

        btnAddNote.setOnClickListener(v -> startActivity(new Intent(NoteListActivity.this, AddEditNoteActivity.class)));

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (adapter == null) return true;
                if (newText.trim().isEmpty()) {
                    loadNotes();
                } else {
                    noteList = db.searchNotes(newText);
                    adapter.updateList(noteList);
                    txtEmpty.setVisibility((noteList == null || noteList.isEmpty()) ? View.VISIBLE : View.GONE);
                }
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {
        noteList = db.getAllNotes();
        if (noteList == null) noteList = new ArrayList<>();
        if (adapter == null) {
            adapter = new NoteAdapter(this, noteList);
            recycler.setAdapter(adapter);
        } else adapter.updateList(noteList);

        txtEmpty.setVisibility(noteList.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
