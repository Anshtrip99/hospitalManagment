package comgsspring.hospitalManagment.repository

import comgsspring.hospitalManagment.entity.Doctor
import org.springframework.data.jpa.repository.JpaRepository

interface DoctorRepository : JpaRepository<Doctor, Long> {
}