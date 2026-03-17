package com.example.studynotesapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studynotesapp.R;
import com.example.studynotesapp.ViewNoteActivity;
import com.example.studynotesapp.model.NoteModel;

import java.util.List;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder> {

    private Context context;
    private List<NoteModel> noteList;

    public NotesAdapter(Context context, List<NoteModel> noteList) {
        this.context = context;
        this.noteList = noteList;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        NoteModel note = noteList.get(position);
        holder.tvSubject.setText(note.getSubject());
        holder.tvTitle.setText(note.getTitle());
        holder.tvUploader.setText("By: " + note.getUploader());
        holder.tvDate.setText(note.getUploadDate());

        holder.btnView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ViewNoteActivity.class);
            intent.putExtra("pdfUrl", note.getPdfUrl());
            intent.putExtra("title", note.getTitle());
            intent.putExtra("subject", note.getSubject());
            intent.putExtra("uploader", note.getUploader());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubject, tvTitle, tvUploader, tvDate;
        Button btnView;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.tvSubject);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvUploader = itemView.findViewById(R.id.tvUploader);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnView = itemView.findViewById(R.id.btnView);
        }
    }
}
