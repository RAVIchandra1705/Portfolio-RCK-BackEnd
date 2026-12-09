package com.example.RCK_BackEnd.controller;



import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.RCK_BackEnd.entity.PortfolioAsset;
import com.example.RCK_BackEnd.service.AssetService;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "http://localhost:5173")
public class AssetController {

	private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    // 1. Upload Certification
    @PostMapping("/upload")
    public ResponseEntity<String> uploadCertification(
            @RequestParam("title") String title,
            @RequestParam("file") MultipartFile file) throws IOException {
        PortfolioAsset saved = assetService.storeAsset(title, "CERTIFICATION", file);
        return ResponseEntity.ok("Certification uploaded successfully with ID: " + saved.getId());
    }

    // 2. Fetch list of all Certifications
    @GetMapping("/certifications")
    public ResponseEntity<?> listCertifications() {
        List<Object> response = new ArrayList<>();

        for (PortfolioAsset cert : assetService.getAllCertifications()) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", cert.getId());
            map.put("title", cert.getTitle());
            map.put("fileName", cert.getFileName());
            map.put("fileType", cert.getFileType());
            response.add(map);
        }

        return ResponseEntity.ok(response);
    }

    // 3. View or Download a specific Certification file
    @GetMapping("/file/{id}")
    public ResponseEntity<byte[]> getAssetFile(
            @PathVariable Long id,
            @RequestParam(defaultValue = "inline") String mode) {
        PortfolioAsset asset = assetService.getAssetById(id);

        String disposition = mode.equalsIgnoreCase("download") ? "attachment" : "inline";

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(asset.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition + "; filename=\"" + asset.getFileName() + "\"")
                .body(asset.getFileData());
    }
}
