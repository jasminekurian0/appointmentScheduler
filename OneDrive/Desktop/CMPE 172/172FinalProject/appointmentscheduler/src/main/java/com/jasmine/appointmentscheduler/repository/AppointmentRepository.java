package com.jasmine.appointmentscheduler.repository;

import com.jasmine.appointmentscheduler.model.Appointment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppointmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public AppointmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int countBookingsForSlot(int slotId) {
        String sql = """
            SELECT COUNT(*)
            FROM appointments
            WHERE slot_id = ?
            AND status = 'BOOKED'
            """;

        return jdbcTemplate.queryForObject(sql, Integer.class, slotId);
    }

    public int getSlotCapacity(int slotId) {
        String sql = """
            SELECT capacity
            FROM class_slots
            WHERE slot_id = ?
            """;

        return jdbcTemplate.queryForObject(sql, Integer.class, slotId);
    }

    public boolean customerAlreadyBookedSlot(int customerId, int slotId) {
        String sql = """
            SELECT COUNT(*)
            FROM appointments
            WHERE customer_id = ?
            AND slot_id = ?
            AND status = 'BOOKED'
            """;

        int count = jdbcTemplate.queryForObject(sql, Integer.class, customerId, slotId);

        return count > 0;
    }

    public void createAppointment(int customerId, int slotId) {
        String sql = """
            INSERT INTO appointments(customer_id, slot_id, status)
            VALUES (?, ?, 'BOOKED')
            """;

        jdbcTemplate.update(sql, customerId, slotId);
    }

    public List<Appointment> getAppointmentsForCustomer(int customerId) {
        String sql = """
            SELECT
                a.appointment_id,
                a.customer_id,
                a.slot_id,
                u.name AS customer_name,
                dc.class_name,
                instructor.name AS instructor_name,
                cs.class_date,
                cs.start_time,
                cs.end_time,
                a.status
            FROM appointments a
            JOIN users u ON a.customer_id = u.user_id
            JOIN class_slots cs ON a.slot_id = cs.slot_id
            JOIN dance_classes dc ON cs.class_id = dc.class_id
            JOIN users instructor ON cs.instructor_id = instructor.user_id
            WHERE a.customer_id = ?
            AND a.status = 'BOOKED'
            ORDER BY cs.class_date, cs.start_time
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Appointment appointment = new Appointment();

            appointment.setAppointmentId(rs.getInt("appointment_id"));
            appointment.setCustomerId(rs.getInt("customer_id"));
            appointment.setSlotId(rs.getInt("slot_id"));
            appointment.setCustomerName(rs.getString("customer_name"));
            appointment.setClassName(rs.getString("class_name"));
            appointment.setInstructorName(rs.getString("instructor_name"));
            appointment.setClassDate(rs.getString("class_date"));
            appointment.setStartTime(rs.getString("start_time"));
            appointment.setEndTime(rs.getString("end_time"));
            appointment.setStatus(rs.getString("status"));

            return appointment;
        }, customerId);
    }

    public List<Appointment> getAllAppointments() {
        String sql = """
            SELECT
                a.appointment_id,
                a.customer_id,
                a.slot_id,
                u.name AS customer_name,
                dc.class_name,
                instructor.name AS instructor_name,
                cs.class_date,
                cs.start_time,
                cs.end_time,
                a.status
            FROM appointments a
            JOIN users u ON a.customer_id = u.user_id
            JOIN class_slots cs ON a.slot_id = cs.slot_id
            JOIN dance_classes dc ON cs.class_id = dc.class_id
            JOIN users instructor ON cs.instructor_id = instructor.user_id
            ORDER BY cs.class_date, cs.start_time
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Appointment appointment = new Appointment();

            appointment.setAppointmentId(rs.getInt("appointment_id"));
            appointment.setCustomerId(rs.getInt("customer_id"));
            appointment.setSlotId(rs.getInt("slot_id"));
            appointment.setCustomerName(rs.getString("customer_name"));
            appointment.setClassName(rs.getString("class_name"));
            appointment.setInstructorName(rs.getString("instructor_name"));
            appointment.setClassDate(rs.getString("class_date"));
            appointment.setStartTime(rs.getString("start_time"));
            appointment.setEndTime(rs.getString("end_time"));
            appointment.setStatus(rs.getString("status"));

            return appointment;
        });
    }

    public void cancelAppointment(int appointmentId, int customerId) {
        String sql = """
            UPDATE appointments
            SET status = 'CANCELLED'
            WHERE appointment_id = ?
            AND customer_id = ?
            """;

        jdbcTemplate.update(sql, appointmentId, customerId);
    }
}