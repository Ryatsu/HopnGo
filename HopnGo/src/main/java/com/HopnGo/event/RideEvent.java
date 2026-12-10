package com.HopnGo.event;

public class RideEvent {

    private final Long rideId;
    private final String eventType;
    private final String message;

    public RideEvent(Long rideId, String eventType, String message) {
        this.rideId = rideId;
        this.eventType = eventType;
        this.message = message;
    }

    public Long getRideId() {
        return rideId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getMessage() {
        return message;
    }
}