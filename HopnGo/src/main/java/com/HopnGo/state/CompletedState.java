package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public class CompletedState implements RideState {

    @Override
    public String getStatus() {
        return RideEntity.COMPLETED;
    }

    @Override
    public void accept(RideEntity ride) {
        throw new IllegalStateException("Completed ride cannot be accepted");
    }

    @Override
    public void cancel(RideEntity ride) {
        throw new IllegalStateException("Completed ride cannot be cancelled");
    }

    @Override
    public void start(RideEntity ride) {
        throw new IllegalStateException("Completed ride cannot be started");
    }

    @Override
    public void complete(RideEntity ride) {
        throw new IllegalStateException("Ride is already completed");
    }
}