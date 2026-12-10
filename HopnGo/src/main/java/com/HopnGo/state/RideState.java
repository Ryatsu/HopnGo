package com.HopnGo.state;

import com.HopnGo.entity.RideEntity;

public interface RideState {

    String getStatus();

    void accept(RideEntity ride);

    void cancel(RideEntity ride);

    void start(RideEntity ride);

    void complete(RideEntity ride);
}