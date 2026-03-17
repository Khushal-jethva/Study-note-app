package com.example.studynotesapp;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.studynotesapp.model.NoteModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class UploadActivity extends AppCompatActivity {

    private static final int PICK_PDF_REQUEST = 1;

    private EditText etSubject, etTitle, etDescription;
    private Button btnSelectPdf, btnUpload;
    private TextView tvSelectedFile;

    private Uri pdfUri;
    private ProgressDialog progressDialog;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        storageReference = FirebaseStorage.getInstance().getReference();

        etSubject = findViewById(R.id.etSubject);
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSelectPdf = findViewById(R.id.btnSelectPdf);
        btnUpload = findViewById(R.id.btnUpload);
        tvSelectedFile = findViewById(R.id.tvSelectedFile);

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Uploading Note...");
        progressDialog.setCancelable(false);

        btnSelectPdf.setOnClickListener(v -> selectPdfFile());
        btnUpload.setOnClickListener(v -> uploadFile());
    }

    private void selectPdfFile() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("application/pdf");
        startActivityForResult(Intent.createChooser(intent, "Select PDF"), PICK_PDF_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_PDF_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            pdfUri = data.getData();
            tvSelectedFile.setText("PDF Selected: " + pdfUri.getLastPathSegment());
        }
    }

    private void uploadFile() {
        String subject = etSubject.getText().toString().trim();
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (TextUtils.isEmpty(subject)) {
            etSubject.setError("Subject is required");
            return;
        }
        if (TextUtils.isEmpty(title)) {
            etTitle.setError("Title is required");
            return;
        }
        if (pdfUri == null) {
            Toast.makeText(this, "Please select a PDF file", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.show();

        StorageReference fileReference = storageReference.child("notes/" + System.currentTimeMillis() + ".pdf");
        fileReference.putFile(pdfUri)
                .addOnSuccessListener(taskSnapshot -> fileReference.getDownloadUrl().addOnSuccessListener(uri -> {
                    FirebaseUser user = mAuth.getCurrentUser();
                    String uploader = (user != null && user.getEmail() != null) ? user.getEmail() : "Unknown";
                    String uploadDate = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date());

                    NoteModel note = new NoteModel(
                            null,
                            subject,
                            title,
                            description,
                            uploader,
                            uri.toString(),
                            uploadDate
                    );

                    db.collection("notes").add(note)
                            .addOnSuccessListener(documentReference -> {
                                progressDialog.dismiss();
                                Toast.makeText(UploadActivity.this, "Upload Successful", Toast.LENGTH_SHORT).show();
                                finish();
                            })
                            .addOnFailureListener(e -> {
                                progressDialog.dismiss();
                                Toast.makeText(UploadActivity.this, "Error storing data", Toast.LENGTH_SHORT).show();
                            });
                }))
                .addOnFailureListener(e -> {
                    progressDialog.dismiss();
                    Toast.makeText(UploadActivity.this, "Upload Failed", Toast.LENGTH_SHORT).show();
                });
    }
}
