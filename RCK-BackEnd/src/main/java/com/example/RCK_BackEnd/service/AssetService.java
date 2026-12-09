package com.example.RCK_BackEnd.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.RCK_BackEnd.entity.PortfolioAsset;
import com.example.RCK_BackEnd.repository.PortfolioAssetRepository;

@Service
public class AssetService {
	private final PortfolioAssetRepository assetRepository;

    public AssetService(PortfolioAssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    // Upload and save file into MySQL
    public PortfolioAsset storeAsset(String title, String category, MultipartFile file) throws IOException {
        PortfolioAsset asset = new PortfolioAsset(
                title,
                category.toUpperCase(),
                file.getOriginalFilename(),
                file.getContentType(),
                file.getBytes()
        );
        return assetRepository.save(asset);
    }

    // Get all certifications metadata
    public List<PortfolioAsset> getAllCertifications() {
        return assetRepository.findByCategory("CERTIFICATION");
    }

    // Get single file by ID for viewing/downloading
    public PortfolioAsset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found with ID: " + id));
    }
}
