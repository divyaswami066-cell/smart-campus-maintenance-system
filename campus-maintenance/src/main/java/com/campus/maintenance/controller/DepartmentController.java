package com.campus.maintenance.controller;
import com.campus.maintenance.model.*; import com.campus.maintenance.repository.*; import com.campus.maintenance.exception.*; import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/departments") public class DepartmentController {
 private final DepartmentRepository repo; private final AssetRepository assets; private final com.campus.maintenance.repository.UserRepository users; public DepartmentController(DepartmentRepository r,AssetRepository a,com.campus.maintenance.repository.UserRepository u){repo=r;assets=a;users=u;}
 @PostMapping public Department add(@Valid @RequestBody Department d){return repo.save(d);} @GetMapping public List<Department> all(){return repo.findAll();}
 @GetMapping("/{id}") public Department one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Department not found"));}
 @PutMapping("/{id}") public Department update(@PathVariable Long id,@Valid @RequestBody Department d){Department x=one(id);x.setDepartmentName(d.getDepartmentName());x.setBuilding(d.getBuilding());x.setFloor(d.getFloor());return repo.save(x);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){if(!repo.existsById(id))throw new ResourceNotFoundException("Department not found");if(!assets.findByDepartmentId(id).isEmpty())throw new BusinessValidationException("Department has assets and cannot be deleted");if(!users.findByDepartmentId(id).isEmpty())throw new BusinessValidationException("Department has users and cannot be deleted");repo.deleteById(id);}
}
