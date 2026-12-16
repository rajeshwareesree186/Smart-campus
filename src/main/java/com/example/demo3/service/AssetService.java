
package com.example.demo3.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.model.Asset;
import com.example.demo3.model.AssetStatus;
import com.example.demo3.model.Department;
import com.example.demo3.repository.AssetRepository;
import com.example.demo3.repository.DepartmentRepository;

@Service
public class AssetService {

    private final AssetRepository assetRepository;
    private final DepartmentRepository departmentRepository;

    public AssetService(AssetRepository assetRepository,
                        DepartmentRepository departmentRepository) {
        this.assetRepository = assetRepository;
        this.departmentRepository = departmentRepository;
    }

    public Asset addAsset(Asset asset) {

        if (assetRepository.existsByAssetCode(asset.getAssetCode())) {
            throw new RuntimeException("Asset code already exists");
        }

        Long departmentId = asset.getDepartment().getDepartmentId();

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        asset.setDepartment(department);

        return assetRepository.save(asset);
    }

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset getAssetById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found"));
    }

    public Asset updateAsset(Long id, Asset asset) {

        Asset existing = getAssetById(id);

        existing.setAssetName(asset.getAssetName());
        existing.setAssetCode(asset.getAssetCode());
        existing.setAssetType(asset.getAssetType());
        existing.setLocation(asset.getLocation());
        existing.setPurchaseDate(asset.getPurchaseDate());
        existing.setAssetStatus(asset.getAssetStatus());

        if (asset.getDepartment() != null) {
            Long departmentId = asset.getDepartment().getDepartmentId();

            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new RuntimeException("Department not found"));

            existing.setDepartment(department);
        }

        return assetRepository.save(existing);
    }

    public String deleteAsset(Long id) {
        Asset asset = getAssetById(id);

        assetRepository.delete(asset);

        return "Asset deleted successfully";
    }

    public List<Asset> getAssetsByDepartment(Long departmentId) {
        return assetRepository.findByDepartment_DepartmentId(departmentId);
    }

    public List<Asset> getAssetsByType(String type) {
        return assetRepository.findByAssetTypeIgnoreCase(type);
    }

    public List<Asset> getAssetsByStatus(AssetStatus status) {
        return assetRepository.findByAssetStatus(status);
    }
}
