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
import com.example.tic_ipg204.models.TaskModel;
import com.example.tic_ipg204.ui.AddEditTaskActivity;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private final Context context;
    private ArrayList<TaskModel> list;

    public TaskAdapter(Context context, ArrayList<TaskModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public TaskAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskAdapter.ViewHolder holder, int position) {
        TaskModel t = list.get(position);
        holder.txtTitle.setText(t.getTitle());
        holder.txtDesc.setText(t.getDescription());
        String p = t.getPriority() == 3 ? "Urgent" : (t.getPriority() == 2 ? "Important" : "Normal");
        holder.txtPriority.setText(p);
        holder.txtDue.setText(t.getDueDate() == null ? "" : t.getDueDate());
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, AddEditTaskActivity.class);
            i.putExtra("taskId", t.getId());
            i.putExtra("title", t.getTitle());
            i.putExtra("desc", t.getDescription());
            i.putExtra("priority", t.getPriority());
            i.putExtra("due", t.getDueDate());
            i.putExtra("isDone", t.isDone());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return list == null ? 0 : list.size(); }

    @SuppressLint("NotifyDataSetChanged")
    public void updateList(ArrayList<TaskModel> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTitle, txtDesc, txtPriority, txtDue;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTaskTitle);
            txtDesc = itemView.findViewById(R.id.txtTaskDesc);
            txtPriority = itemView.findViewById(R.id.txtTaskPriority);
            txtDue = itemView.findViewById(R.id.txtTaskDue);
        }
    }
}
