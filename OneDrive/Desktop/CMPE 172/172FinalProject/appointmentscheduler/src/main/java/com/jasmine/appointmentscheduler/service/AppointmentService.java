package com.jasmine.appointmentscheduler.service;

import com.jasmine.appointmentscheduler.external.MockNotificationService;
import com.jasmine.appointmentscheduler.model.Appointment;
import com.jasmine.appointmentscheduler.repository.AppointmentRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final MockNotificationService mockNotificationService;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            MockNotificationService mockNotificationService
    ) {
        this.appointmentRepository = appointmentRepository;
        this.mockNotificationService = mockNotificationService;
    }

    @Transactional
    public synchronized String bookAppointment(int customerId, int slotId) {

        if (appointmentRepository.customerAlreadyBookedSlot(customerId, slotId)) {
            return "DUPLICATE";
        }

        int currentBookings = appointmentRepository.countBookingsForSlot(slotId);
        int capacity = appointmentRepository.getSlotCapacity(slotId);

        if (currentBookings >= capacity) {
            return "FULL";
        }

        try {
            appointmentRepository.createAppointment(customerId, slotId);
            mockNotificationService.sendBookingConfirmation(customerId, slotId);
            return "SUCCESS";
        } catch (DuplicateKeyException e) {
            return "DUPLICATE";
        }
    }

    public List<Appointment> getAppointmentsForCustomer(int customerId) {
        return appointmentRepository.getAppointmentsForCustomer(customerId);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.getAllAppointments();
    }

    @Transactional
    public void cancelAppointment(int appointmentId, int customerId) {
        appointmentRepository.cancelAppointment(appointmentId, customerId);
        mockNotificationService.sendCancellationNotice(customerId, appointmentId);
    }
}