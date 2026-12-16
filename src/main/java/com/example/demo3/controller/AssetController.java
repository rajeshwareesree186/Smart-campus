
package com.example.demo3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo3.model.Asset;
import com.example.demo3.model.AssetStatus;
import com.example.demo3.service.AssetService;

@RestController
@RequestMapping("/api/assets")
@CrossOrigin(origins = "*")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    public Asset addAsset(@RequestBody Asset asset) {
        return assetService.addAsset(asset);
    }

    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @GetMapping("/{id}")
    public Asset getAssetById(@PathVariable Long id) {
        return assetService.getAssetById(id);
    }

    @PutMapping("/{id}")
    public Asset updateAsset(@PathVariable Long id,
                             @RequestBody Asset asset) {
        return assetService.updateAsset(id, asset);
    }

    @DeleteMapping("/{id}")
    public String deleteAsset(@PathVariable Long id) {
        return assetService.deleteAsset(id);
    }

    @GetMapping("/department/{id}")
    public List<Asset> getAssetsByDepartment(@PathVariable Long id) {
        return assetService.getAssetsByDepartment(id);
    }

    @GetMapping("/type/{type}")
    public List<Asset> getAssetsByType(@PathVariable String type) {
        return assetService.getAssetsByType(type);
    }

    @GetMapping("/status/{status}")
    public List<Asset> getAssetsByStatus(@PathVariable AssetStatus status) {
        return assetService.getAssetsByStatus(status);
    }
}
