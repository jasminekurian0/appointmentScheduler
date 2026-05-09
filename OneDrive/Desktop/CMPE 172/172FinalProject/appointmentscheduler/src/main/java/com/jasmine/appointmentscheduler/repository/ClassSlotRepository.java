package com.jasmine.appointmentscheduler.repository;

import com.jasmine.appointmentscheduler.model.ClassSlot;
import com.jasmine.appointmentscheduler.model.DanceClass;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClassSlotRepository {

    private final JdbcTemplate jdbcTemplate;

    public ClassSlotRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ClassSlot> getAllClassSlots() {
        String sql = """
            SELECT
                cs.slot_id,
                cs.class_id,
                cs.instructor_id,
                dc.class_name,
                u.name AS instructor_name,
                cs.class_date,
                cs.start_time,
                cs.end_time,
                cs.capacity,
                COUNT(a.appointment_id) AS spots_booked,
                (cs.capacity - COUNT(a.appointment_id)) AS spots_remaining
            FROM class_slots cs
            JOIN dance_classes dc ON cs.class_id = dc.class_id
            JOIN users u ON cs.instructor_id = u.user_id
            LEFT JOIN appointments a
                ON cs.slot_id = a.slot_id
                AND a.status = 'BOOKED'
            WHERE cs.status = 'ACTIVE'
            GROUP BY cs.slot_id
            ORDER BY cs.class_date, cs.start_time
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            ClassSlot slot = new ClassSlot();

            slot.setSlotId(rs.getInt("slot_id"));
            slot.setClassId(rs.getInt("class_id"));
            slot.setInstructorId(rs.getInt("instructor_id"));
            slot.setClassName(rs.getString("class_name"));
            slot.setInstructorName(rs.getString("instructor_name"));
            slot.setClassDate(rs.getString("class_date"));
            slot.setStartTime(rs.getString("start_time"));
            slot.setEndTime(rs.getString("end_time"));
            slot.setCapacity(rs.getInt("capacity"));
            slot.setSpotsBooked(rs.getInt("spots_booked"));
            slot.setSpotsRemaining(rs.getInt("spots_remaining"));

            return slot;
        });
    }

    public List<DanceClass> getAllDanceClasses() {
        String sql = """
            SELECT class_id, class_name, description, duration_minutes, difficulty_level
            FROM dance_classes
            ORDER BY class_name
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            DanceClass danceClass = new DanceClass();

            danceClass.setClassId(rs.getInt("class_id"));
            danceClass.setClassName(rs.getString("class_name"));
            danceClass.setDescription(rs.getString("description"));
            danceClass.setDurationMinutes(rs.getInt("duration_minutes"));
            danceClass.setDifficultyLevel(rs.getString("difficulty_level"));

            return danceClass;
        });
    }

    public void addClassSlot(
            int classId,
            int instructorId,
            String classDate,
            String startTime,
            String endTime,
            int capacity
    ) {
        String sql = """
            INSERT INTO class_slots(class_id, instructor_id, class_date, start_time, end_time, capacity, status)
            VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')
            """;

        jdbcTemplate.update(sql, classId, instructorId, classDate, startTime, endTime, capacity);
    }

    public void cancelClassSlot(int slotId, int instructorId) {
        String sql = """
            UPDATE class_slots
            SET status = 'CANCELLED'
            WHERE slot_id = ?
            AND instructor_id = ?
            """;

        jdbcTemplate.update(sql, slotId, instructorId);
    }
}