package com.campus.maintenance.repository; import com.campus.maintenance.model.MaintenanceUpdate; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface MaintenanceUpdateRepository extends JpaRepository<MaintenanceUpdate,Long> { List<MaintenanceUpdate> findByRequestIdOrderByUpdatedAtAsc(Long id); }
