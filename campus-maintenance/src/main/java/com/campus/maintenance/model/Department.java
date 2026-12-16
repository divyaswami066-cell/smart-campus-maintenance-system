package com.campus.maintenance.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="department_id") private Long id;
 @NotBlank @Size(max=100) @Column(name="department_name",nullable=false,length=100) private String departmentName;
 @NotBlank @Size(max=100) private String building;
 private Integer floor;
 @OneToMany(mappedBy="department",fetch=FetchType.LAZY) private java.util.List<User> users=new java.util.ArrayList<>();
 @OneToMany(mappedBy="department",fetch=FetchType.LAZY) private java.util.List<Asset> assets=new java.util.ArrayList<>();
 public Long getId(){return id;} public String getDepartmentName(){return departmentName;} public void setDepartmentName(String v){departmentName=v;} public String getBuilding(){return building;} public void setBuilding(String v){building=v;} public Integer getFloor(){return floor;} public void setFloor(Integer v){floor=v;}
}
