package com.campus.maintenance.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDateTime;
@Entity @Table(name="maintenance_updates")
public class MaintenanceUpdate {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="update_id") private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="request_id",nullable=false) private ServiceRequest request;
 // Existing history uses updated_by as the valid technician FK. The newer technician_id
 // column contains orphaned legacy values, so keep it as a scalar until that data is reconciled.
 @ManyToOne(optional=false) @JoinColumn(name="updated_by",nullable=false) private User technician;
 @Column(name="technician_id",nullable=false) private Long technicianId;
 @NotBlank @Column(name="update_description",columnDefinition="TEXT",nullable=false) private String updateDescription;
 @NotBlank @Pattern(regexp="OPEN|ASSIGNED|IN_PROGRESS|RESOLVED|CLOSED") @Column(name="updated_status",nullable=false) private String updatedStatus;
 @Column(name="update_date") private LocalDateTime updatedAt=LocalDateTime.now();
 @PrePersist @PreUpdate private void syncTechnicianId(){if(technician!=null)technicianId=technician.getId();}
 public Long getId(){return id;} public ServiceRequest getRequest(){return request;} public void setRequest(ServiceRequest v){request=v;} public User getTechnician(){return technician;} public void setTechnician(User v){technician=v;} public String getUpdateDescription(){return updateDescription;} public void setUpdateDescription(String v){updateDescription=v;} public String getUpdatedStatus(){return updatedStatus;} public void setUpdatedStatus(String v){updatedStatus=v;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
