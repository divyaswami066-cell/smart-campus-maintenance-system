package com.campus.maintenance.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDate;
@Entity @Table(name="assets",uniqueConstraints=@UniqueConstraint(columnNames="asset_code"))
public class Asset {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="asset_id") private Long id;
 @NotBlank @Size(max=100) @Column(name="asset_name",nullable=false) private String assetName;
 @NotBlank @Size(max=50) @Column(name="asset_code",nullable=false) private String assetCode;
 @NotBlank @Size(max=50) @Column(name="asset_type",nullable=false) private String assetType;
 @ManyToOne @JoinColumn(name="department_id") private Department department;
 @OneToMany(mappedBy="asset",fetch=FetchType.LAZY) private java.util.List<ServiceRequest> requests=new java.util.ArrayList<>();
 @Size(max=100) private String location; @Column(name="purchase_date") private LocalDate purchaseDate;
 @NotBlank @Pattern(regexp="ACTIVE|INACTIVE") @Column(name="status",nullable=false) private String assetStatus="ACTIVE";
 // The inspected database also has a required asset_status column from an earlier schema revision.
 @Column(name="asset_status",nullable=false) private String legacyAssetStatus="ACTIVE";
 @PrePersist @PreUpdate private void syncLegacyStatus(){legacyAssetStatus=assetStatus;}
 public Long getId(){return id;} public String getAssetName(){return assetName;} public void setAssetName(String v){assetName=v;} public String getAssetCode(){return assetCode;} public void setAssetCode(String v){assetCode=v;} public String getAssetType(){return assetType;} public void setAssetType(String v){assetType=v;} public Department getDepartment(){return department;} public void setDepartment(Department v){department=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public LocalDate getPurchaseDate(){return purchaseDate;} public void setPurchaseDate(LocalDate v){purchaseDate=v;} public String getAssetStatus(){return assetStatus;} public void setAssetStatus(String v){assetStatus=v;}
}
