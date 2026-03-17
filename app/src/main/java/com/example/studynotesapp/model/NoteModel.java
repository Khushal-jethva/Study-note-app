package com.example.studynotesapp.model;

public class NoteModel {
    private String id;
    private String subject;
    private String title;
    private String description;
    private String uploader;
    private String pdfUrl;
    private String uploadDate;

    public NoteModel() {}

    public NoteModel(String id, String subject, String title, String description, String uploader, String pdfUrl, String uploadDate) {
        this.id = id;
        this.subject = subject;
        this.title = title;
        this.description = description;
        this.uploader = uploader;
        this.pdfUrl = pdfUrl;
        this.uploadDate = uploadDate;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getUploader() { return uploader; }
    public void setUploader(String uploader) { this.uploader = uploader; }
    public String getPdfUrl() { return pdfUrl; }
    public void setPdfUrl(String pdfUrl) { this.pdfUrl = pdfUrl; }
    public String getUploadDate() { return uploadDate; }
    public void setUploadDate(String uploadDate) { this.uploadDate = uploadDate; }
}
