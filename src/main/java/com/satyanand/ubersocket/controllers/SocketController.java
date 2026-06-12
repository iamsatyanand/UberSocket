package com.satyanand.ubersocket.controllers;

import com.satyanand.ubersocket.client.GrpcClient;
import com.satyanand.ubersocket.dto.RideAcceptanceDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class SocketController {

    private final GrpcClient grpcClient;

    @MessageMapping("/ride-acceptance")
    private void receiveRideAcceptance(RideAcceptanceDTO rideAcceptanceDTO){
        //TODO: send an API to booking service to update the booking status
        try{

            boolean success = grpcClient.acceptRide(rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId());
            if(success){
                log.info("Ride acceptance successful : driverId = {}, bookingId = {}",
                        rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId());
            }
            else {
                log.info("Ride acceptance failed : driverId = {}, bookingId = {}",
                        rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId());
            }

        }catch (Exception e){
            log.error("Error processing ride acceptance : driverId = {}, bookingId = {}",
                    rideAcceptanceDTO.getDriverId(), rideAcceptanceDTO.getBookingId(), e);
        }
    }

}

// ubersocket --- gRPC  ---- uber booking service
// to communicate with ubersocket to uber booking service
// we are going to use gRPC call instead of REST API
