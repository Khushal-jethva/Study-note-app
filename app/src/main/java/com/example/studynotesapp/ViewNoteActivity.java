package com.example.studynotesapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ViewNoteActivity extends AppCompatActivity {

    private TextView tvNoteTitle, tvNoteSubject, tvNoteUploader;
    private Button btnOpenPdf;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_note);

        tvNoteTitle = findViewById(R.id.tvNoteTitle);
        tvNoteSubject = findViewById(R.id.tvNoteSubject);
        tvNoteUploader = findViewById(R.id.tvNoteUploader);
        btnOpenPdf = findViewById(R.id.btnOpenPdf);

        Intent intent = getIntent();
        String title = intent.getStringExtra("title");
        String subject = intent.getStringExtra("subject");
        String uploader = intent.getStringExtra("uploader");
        String pdfUrl = intent.getStringExtra("pdfUrl");

        tvNoteTitle.setText(title);
        tvNoteSubject.setText(subject);
        tvNoteUploader.setText("Shared by: " + uploader);

        btnOpenPdf.setOnClickListener(v -> {
            if (pdfUrl != null && !pdfUrl.isEmpty()) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(pdfUrl));
                startActivity(browserIntent);
            }
        });
    }
}
