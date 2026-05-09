package com.jasmine.appointmentscheduler.service;

import com.jasmine.appointmentscheduler.model.ClassSlot;
import com.jasmine.appointmentscheduler.model.DanceClass;
import com.jasmine.appointmentscheduler.repository.ClassSlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassSlotService {

    private final ClassSlotRepository classSlotRepository;

    public ClassSlotService(ClassSlotRepository classSlotRepository) {
        this.classSlotRepository = classSlotRepository;
    }

    public List<ClassSlot> getAllClassSlots() {
        return classSlotRepository.getAllClassSlots();
    }

    public List<DanceClass> getAllDanceClasses() {
        return classSlotRepository.getAllDanceClasses();
    }

    public void addClassSlot(
            int classId,
            int instructorId,
            String classDate,
            String startTime,
            String endTime,
            int capacity
    ) {
        classSlotRepository.addClassSlot(
                classId,
                instructorId,
                classDate,
                startTime,
                endTime,
                capacity
        );
    }

    public void cancelClassSlot(int slotId, int instructorId) {
        classSlotRepository.cancelClassSlot(slotId, instructorId);
    }
}