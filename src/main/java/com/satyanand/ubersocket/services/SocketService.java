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
}
