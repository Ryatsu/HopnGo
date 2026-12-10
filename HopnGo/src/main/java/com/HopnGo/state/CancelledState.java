package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public class CancelledState implements RideState {

    @Override
    public String getStatus() {
        return RideEntity.CANCELLED;
    }

    @Override
    public void accept(RideEntity ride) {
        throw new IllegalStateException("Cancelled ride cannot be accepted");
    }

    @Override
    public void cancel(RideEntity ride) {
        throw new IllegalStateException("Ride is already cancelled");
    }

    @Override
    public void start(RideEntity ride) {
        throw new IllegalStateException("Cancelled ride cannot be started");
    }

    @Override
    public void complete(RideEntity ride) {
        throw new IllegalStateException("Cancelled ride cannot be completed");
    }
}