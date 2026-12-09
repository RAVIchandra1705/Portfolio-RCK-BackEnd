package com.example.RCK_BackEnd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RCK_BackEnd.entity.PortfolioAsset;

public interface PortfolioAssetRepository extends JpaRepository<PortfolioAsset, Long>  {

	List<PortfolioAsset> findByCategory(String category);
}
