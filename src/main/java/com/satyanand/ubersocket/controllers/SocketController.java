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

    }

}
