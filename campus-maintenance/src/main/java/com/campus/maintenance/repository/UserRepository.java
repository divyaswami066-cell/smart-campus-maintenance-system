package com.campus.maintenance.repository; import com.campus.maintenance.model.User; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface UserRepository extends JpaRepository<User,Long> { boolean existsByEmail(String email); List<User> findByRole(String role); List<User> findByDepartmentId(Long id); }
