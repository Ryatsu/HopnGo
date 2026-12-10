package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public class InProgressState implements RideState {

    @Override
    public String getStatus() {
        return RideEntity.IN_PROGRESS;
    }

    @Override
    public void accept(RideEntity ride) {
        throw new IllegalStateException(
            "Ride is already in progress"
        );
    }

    @Override
    public void cancel(RideEntity ride) {
        throw new IllegalStateException(
            "In-progress ride cannot be cancelled"
        );
    }

    @Override
    public void start(RideEntity ride) {
        throw new IllegalStateException(
            "Trip has already started"
        );
    }

    @Override
    public void complete(RideEntity ride) {
        ride.setCurrentState(new CompletedState());
    }
}