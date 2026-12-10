package com.HopnGo.service;

import com.HopnGo.entity.RideEntity;
import com.HopnGo.event.RideEvent;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class RideEventPublisher {

    private final ApplicationEventPublisher eventPublisher;

    public RideEventPublisher(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void publish(RideEntity ride, String eventType, String message) {

        System.out.println(">>> PUBLISHING RIDE EVENT: " + eventType);

        eventPublisher.publishEvent(
            new RideEvent(ride.getRideId(), eventType, message)
        );

        System.out.println(">>> RIDE EVENT PUBLISHED: " + eventType);
    }
}