package com.campus.maintenance.controller;
import com.campus.maintenance.model.*; import com.campus.maintenance.repository.*; import com.campus.maintenance.exception.*; import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/users") public class UserController {
 private final UserRepository repo; private final DepartmentRepository departments; public UserController(UserRepository r,DepartmentRepository d){repo=r;departments=d;}
 @PostMapping public User add(@Valid @RequestBody User u){if(repo.existsByEmail(u.getEmail()))throw new BusinessValidationException("Email already exists");return repo.save(u);}
 @GetMapping public List<User> all(){return repo.findAll();} @GetMapping("/{id}") public User one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));}
 @GetMapping("/role/{role}") public List<User> role(@PathVariable String role){return repo.findByRole(role.toUpperCase());} @GetMapping("/department/{id}") public List<User> department(@PathVariable Long id){return repo.findByDepartmentId(id);}
 @PutMapping("/{id}") public User update(@PathVariable Long id,@Valid @RequestBody User u){User x=one(id);if(!x.getEmail().equals(u.getEmail())&&repo.existsByEmail(u.getEmail()))throw new BusinessValidationException("Email already exists");x.setName(u.getName());x.setEmail(u.getEmail());if(u.getPassword()!=null&&!u.getPassword().isBlank())x.setPassword(u.getPassword());x.setPhone(u.getPhone());x.setRole(u.getRole());x.setDepartment(u.getDepartment());return repo.save(x);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.delete(one(id));}
}
