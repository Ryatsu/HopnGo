package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public class AcceptedState implements RideState {

    @Override
    public String getStatus() {
        return RideEntity.ACCEPTED;
    }

    @Override
    public void accept(RideEntity ride) {
        throw new IllegalStateException(
            "Ride is already accepted"
        );
    }

    @Override
    public void cancel(RideEntity ride) {
        ride.setCurrentState(new CancelledState());
    }

    @Override
    public void start(RideEntity ride) {
        ride.setCurrentState(new InProgressState());
    }

    @Override
    public void complete(RideEntity ride) {
        throw new IllegalStateException(
            "Ride must be in progress before completing"
        );
    }
}