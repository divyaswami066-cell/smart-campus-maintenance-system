package com.campus.maintenance.repository; import com.campus.maintenance.model.Department; import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepository extends JpaRepository<Department,Long> {}
