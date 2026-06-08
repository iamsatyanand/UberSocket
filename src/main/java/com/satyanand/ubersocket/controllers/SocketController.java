package com.satyanand.ubersocket.controllers;

import com.satyanand.ubersocket.dto.RideAcceptanceDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class SocketController {

    @MessageMapping("/ride-acceptance")
    private void receiveRideAcceptance(RideAcceptanceDTO rideAcceptanceDTO){
        //TODO: send an API to booking service to update the booking status
    }

}

// ubersocket --- gRPC  ---- uber booking service
// to communicate with ubersocket to uber booking service
// we are going to use gRPC call instead of REST API
