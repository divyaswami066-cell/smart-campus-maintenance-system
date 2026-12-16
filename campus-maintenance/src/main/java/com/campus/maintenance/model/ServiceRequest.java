package com.campus.maintenance.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDateTime;
@Entity @Table(name="service_requests")
public class ServiceRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="request_id") private Long id;
 @NotBlank @Size(max=150) private String title; @NotBlank @Column(columnDefinition="TEXT") private String description;
 @NotBlank @Pattern(regexp="LOW|MEDIUM|HIGH") private String priority;
 @NotBlank @Pattern(regexp="OPEN|ASSIGNED|IN_PROGRESS|RESOLVED|CLOSED") private String status="OPEN";
 @ManyToOne(optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
 @ManyToOne(optional=false) @JoinColumn(name="asset_id",nullable=false) private Asset asset;
 @ManyToOne @JoinColumn(name="technician_id") private User technician;
 @OneToMany(mappedBy="request",fetch=FetchType.LAZY) private java.util.List<MaintenanceUpdate> maintenanceUpdates=new java.util.ArrayList<>();
 @Column(name="request_date",updatable=false) private LocalDateTime createdAt=LocalDateTime.now(); @Column(name="resolution_date") private LocalDateTime resolvedAt;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public String getPriority(){return priority;} public void setPriority(String v){priority=v;} public String getStatus(){return status;} public void setStatus(String v){status=v;} public User getUser(){return user;} public void setUser(User v){user=v;} public Asset getAsset(){return asset;} public void setAsset(Asset v){asset=v;} public User getTechnician(){return technician;} public void setTechnician(User v){technician=v;} public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getResolvedAt(){return resolvedAt;} public void setResolvedAt(LocalDateTime v){resolvedAt=v;}
}
