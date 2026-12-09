package com.example.RCK_BackEnd.entity;



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "portfolio_assets")
public class PortfolioAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;          // e.g., "AWS Certified Cloud Practitioner"

    @Column(nullable = false)
    private String category;       // "CERTIFICATION" or "RESUME"

    @Column(nullable = false)
    private String fileName;       // e.g., "aws-cert.pdf"

    @Column(nullable = false)
    private String fileType;       // e.g., "application/pdf" or "image/png"

    @Lob
    @Column(name = "file_data", columnDefinition = "LONGBLOB", nullable = false)
    private byte[] fileData;

    private LocalDateTime uploadedAt = LocalDateTime.now();

    // Constructors
    public PortfolioAsset() {}

    public PortfolioAsset(String title, String category, String fileName, String fileType, byte[] fileData) {
        this.title = title;
        this.category = category;
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileData = fileData;
    }

    // Getters and Setters
    public Long getId() { return id; }
    
    public String getTitle() { return title; }
   
    public void setTitle(String title) { this.title = title; }
    
    public String getCategory() { return category; }
    
    public void setCategory(String category) { this.category = category; }
    
    public String getFileName() { return fileName; }
    
    public void setFileName(String fileName) { this.fileName = fileName; }
    
    public String getFileType() { return fileType; }
    
    public void setFileType(String fileType) { this.fileType = fileType; }
    
    public byte[] getFileData() { return fileData; }
    
    public void setFileData(byte[] fileData) { this.fileData = fileData; }
    
    public LocalDateTime getUploadedAt() { return uploadedAt; }
}
