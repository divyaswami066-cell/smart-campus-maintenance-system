package com.campus.maintenance.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="users", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="user_id") private Long id;
 @NotBlank @Size(max=100) private String name;
 // Legacy full_name is required by the inspected existing schema; keep it synchronized without removing data.
 @Column(name="full_name",nullable=false,length=100) private String legacyFullName;
 @jakarta.persistence.PrePersist @jakarta.persistence.PreUpdate private void syncLegacyName(){legacyFullName=name;}
 @Email @NotBlank @Size(max=100) private String email;
 @NotBlank @Size(min=8,max=255) @com.fasterxml.jackson.annotation.JsonProperty(access=com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY) private String password; @Size(max=15) private String phone;
 @NotBlank @Pattern(regexp="ADMIN|STUDENT|FACULTY|TECHNICIAN") private String role;
 @ManyToOne @JoinColumn(name="department_id") private Department department;
 @OneToMany(mappedBy="user",fetch=FetchType.LAZY) private java.util.List<ServiceRequest> createdRequests=new java.util.ArrayList<>();
 @OneToMany(mappedBy="technician",fetch=FetchType.LAZY) private java.util.List<ServiceRequest> assignedRequests=new java.util.ArrayList<>();
 @OneToMany(mappedBy="technician",fetch=FetchType.LAZY) private java.util.List<MaintenanceUpdate> maintenanceUpdates=new java.util.ArrayList<>();
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPassword(){return password;} public void setPassword(String v){password=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getRole(){return role;} public void setRole(String v){role=v;} public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;}
}
