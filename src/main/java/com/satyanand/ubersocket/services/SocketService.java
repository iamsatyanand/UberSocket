package com.satyanand.ubersocket.services;

import com.satyanand.ubersocket.dto.DriverNotificationDTO;
import com.satyanand.ubersocket.dto.RideRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SocketService {

     private final SimpMessagingTemplate simpMessagingTemplate;

     public void notifyDriversForNewRide(RideRequestDTO requestDTO){
          DriverNotificationDTO driverNotificationDTO = DriverNotificationDTO.builder()
                  .pickUpLocationLatitude(requestDTO.getPickUpLocationLatitude())
                  .pickUpLocationLongitude(requestDTO.getPickUpLocationLongitude())
                  .bookingId(requestDTO.getBookingId())
                  .build();

          for(Integer driverId : requestDTO.getDriverIds()){
               simpMessagingTemplate.convertAndSend("/topic/new-ride/"+driverId, driverNotificationDTO);
          }


     }

     // flow after drivers getting notified
     // if any driver accepts the ride
     // from webclient(frontend) we are going to receive that ride acceptance request in socket service
     // then socket service si going to make a gRPC call to booking service
     // and booking service is going to take the protocol buffer
     // from protocol buffer it will take the bookingId and driverId and
     // it will update that particular booking with the newly found driver
}
