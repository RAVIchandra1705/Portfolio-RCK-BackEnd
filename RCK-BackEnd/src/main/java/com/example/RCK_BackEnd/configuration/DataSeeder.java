package com.example.RCK_BackEnd.configuration;

import java.nio.file.Files;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.example.RCK_BackEnd.entity.PortfolioAsset;
import com.example.RCK_BackEnd.repository.PortfolioAssetRepository;



@Component
public class DataSeeder implements CommandLineRunner{
	
	
	private final PortfolioAssetRepository assetRepository;

    public DataSeeder(PortfolioAssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Only insert if database is empty so it doesn't duplicate on restart
        if (assetRepository.count() == 0) {
            saveSeedFile("Software Development Certificate", "CERTIFICATION", "SWFinal.pdf", "application/pdf");
            saveSeedFile("AI Internship Certificate", "CERTIFICATION", "AI_intern.pdf", "application/pdf");
            saveSeedFile("Android App Development", "CERTIFICATION", "AndroidAppDev.pdf", "application/pdf");
            saveSeedFile("AWS Workshop Certificate", "CERTIFICATION", "AWSWorkshop1.pdf", "application/pdf");
            saveSeedFile("Python for Data Science", "CERTIFICATION", "Python_Coursera.pdf", "application/pdf");
            saveSeedFile("Paper Publish Certificate", "CERTIFICATION", "Paper_publish.png", "image/png");
            

            System.out.println("✅ All 7 Certifications seeded into MySQL database!");
        }
     // ✅ Add this right below so ID 7 is inserted if only 6 rows exist:
        if (assetRepository.count() == 6) {
        	saveSeedFile("Ravichandra Karella Resume", "RESUME", "K_H_V_Ravichandra1.pdf", "application/pdf");
            System.out.println("✅ Resume seeded into MySQL as ID 7!");
        }
    }
    
    private void saveSeedFile(String title, String category, String fileName, String fileType) throws Exception {
        ClassPathResource resource = new ClassPathResource("seed-files/" + fileName);
        byte[] bytes = Files.readAllBytes(resource.getFile().toPath());
        PortfolioAsset asset = new PortfolioAsset(title, category, fileName, fileType, bytes);
        assetRepository.save(asset);
    }
    
}
