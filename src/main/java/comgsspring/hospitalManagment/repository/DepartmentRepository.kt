package comgsspring.hospitalManagment.repository

import comgsspring.hospitalManagment.entity.Department
import org.springframework.data.jpa.repository.JpaRepository

interface DepartmentRepository : JpaRepository<Department, Long> {
}