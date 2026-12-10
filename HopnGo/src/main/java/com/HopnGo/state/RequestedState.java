package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public class RequestedState implements RideState {

    @Override
    public String getStatus() {
        return RideEntity.REQUESTED;
    }

    @Override
    public void accept(RideEntity ride) {
        ride.setCurrentState(new AcceptedState());
    }

    @Override
    public void cancel(RideEntity ride) {
        ride.setCurrentState(new CancelledState());
    }

    @Override
    public void start(RideEntity ride) {
        throw new IllegalStateException(
            "Requested ride cannot be started"
        );
    }

    @Override
    public void complete(RideEntity ride) {
        throw new IllegalStateException(
            "Requested ride cannot be completed"
        );
    }
}