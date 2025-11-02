package com.example.tic_ipg204.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tic_ipg204.R;
import com.example.tic_ipg204.models.NoteModel;
import com.example.tic_ipg204.ui.AddEditNoteActivity;

import java.util.ArrayList;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.ViewHolder> {

    private final Context context;
    private ArrayList<NoteModel> list;

    public NoteAdapter(Context context, ArrayList<NoteModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public NoteAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteAdapter.ViewHolder holder, int position) {
        NoteModel n = list.get(position);
        holder.txtNote.setText(n.getNoteText());
        holder.txtTag.setText(n.getTag());
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, AddEditNoteActivity.class);
            i.putExtra("noteId", n.getId());
            i.putExtra("text", n.getNoteText());
            i.putExtra("tag", n.getTag());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return list == null ? 0 : list.size(); }

    @SuppressLint("NotifyDataSetChanged")
    public void updateList(ArrayList<NoteModel> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNote, txtTag;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNote = itemView.findViewById(R.id.txtNoteText);
            txtTag = itemView.findViewById(R.id.txtNoteTag);
        }
    }
}
