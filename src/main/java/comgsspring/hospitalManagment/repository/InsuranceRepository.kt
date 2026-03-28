package comgsspring.hospitalManagment.repository

import comgsspring.hospitalManagment.entity.Insurance
import org.springframework.data.jpa.repository.JpaRepository

interface InsuranceRepository : JpaRepository<Insurance, Long> {
}