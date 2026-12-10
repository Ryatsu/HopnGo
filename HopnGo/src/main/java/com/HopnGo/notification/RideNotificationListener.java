package com.HopnGo.notification;

import com.HopnGo.event.RideEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class RideNotificationListener {

    @EventListener
    public void handleRideEvent(RideEvent event) {

        System.out.println(">>> LISTENER RECEIVED EVENT!");

        System.out.println("\n========== HOP'NGO NOTIFICATION ==========");
        System.out.println("Ride ID: " + event.getRideId());
        System.out.println("Event: " + event.getEventType());
        System.out.println("Message: " + event.getMessage());
        System.out.println("==========================================\n");
    }
}