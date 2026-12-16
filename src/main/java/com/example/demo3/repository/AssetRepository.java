
package com.example.demo3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.Asset;
import com.example.demo3.model.AssetStatus;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByDepartment_DepartmentId(Long departmentId);

    List<Asset> findByAssetTypeIgnoreCase(String assetType);

    List<Asset> findByAssetStatus(AssetStatus assetStatus);

    boolean existsByAssetCode(String assetCode);
}
