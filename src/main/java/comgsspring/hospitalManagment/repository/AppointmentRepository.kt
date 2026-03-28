package comgsspring.hospitalManagment.repository

import comgsspring.hospitalManagment.entity.Appointment
import org.springframework.data.jpa.repository.JpaRepository

interface AppointmentRepository : JpaRepository<Appointment, Long> {
}