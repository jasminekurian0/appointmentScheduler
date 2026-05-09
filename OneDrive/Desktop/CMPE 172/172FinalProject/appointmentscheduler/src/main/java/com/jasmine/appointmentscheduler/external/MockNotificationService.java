package com.jasmine.appointmentscheduler.external;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MockNotificationService {

    private static final Logger logger = LoggerFactory.getLogger(MockNotificationService.class);

    public void sendBookingConfirmation(int customerId, int slotId) {
        logger.info(
                "Mock notification sent: customer {} successfully reserved class slot {}",
                customerId,
                slotId
        );
    }

    public void sendCancellationNotice(int customerId, int appointmentId) {
        logger.info(
                "Mock notification sent: customer {} cancelled appointment {}",
                customerId,
                appointmentId
        );
    }
}