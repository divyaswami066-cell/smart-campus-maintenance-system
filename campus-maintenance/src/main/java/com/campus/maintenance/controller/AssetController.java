package com.campus.maintenance.controller;
import com.campus.maintenance.model.*; import com.campus.maintenance.repository.*; import com.campus.maintenance.exception.*; import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/assets") public class AssetController {
 private final AssetRepository repo; public AssetController(AssetRepository r){repo=r;}
 @PostMapping public Asset add(@Valid @RequestBody Asset a){if(repo.existsByAssetCode(a.getAssetCode()))throw new BusinessValidationException("Asset code already exists");return repo.save(a);}
 @GetMapping public List<Asset> all(){return repo.findAll();} @GetMapping("/{id}") public Asset one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Asset not found"));}
 @GetMapping("/department/{id}") public List<Asset> department(@PathVariable Long id){return repo.findByDepartmentId(id);} @GetMapping("/type/{type}") public List<Asset> type(@PathVariable String type){return repo.findByAssetTypeIgnoreCase(type);} @GetMapping("/status/{status}") public List<Asset> status(@PathVariable String status){return repo.findByAssetStatusIgnoreCase(status);}
 @PutMapping("/{id}") public Asset update(@PathVariable Long id,@Valid @RequestBody Asset a){Asset x=one(id);x.setAssetName(a.getAssetName());x.setAssetCode(a.getAssetCode());x.setAssetType(a.getAssetType());x.setDepartment(a.getDepartment());x.setLocation(a.getLocation());x.setPurchaseDate(a.getPurchaseDate());x.setAssetStatus(a.getAssetStatus());return repo.save(x);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.delete(one(id));}
}
