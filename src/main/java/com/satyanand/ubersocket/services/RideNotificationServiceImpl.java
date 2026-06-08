package com.satyanand.ubersocket.services;

import com.example.Uber.RideNotificationRequest;
import com.example.Uber.RideNotificationResponse;
import com.example.Uber.RideNotificationServiceGrpc;
import com.satyanand.ubersocket.dto.RideRequestDTO;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RideNotificationServiceImpl extends RideNotificationServiceGrpc.RideNotificationServiceImplBase {

    private final SocketService socketService;


    @Override
    public void notifyDriversForNewRide(RideNotificationRequest request, StreamObserver<RideNotificationResponse> responseObserver) {
        RideRequestDTO requestDTO = RideRequestDTO.builder()
                .pickUpLocationLatitude(request.getPickUpLocationLatitude())
                .pickUpLocationLongitude(request.getPickUpLocationLongitude())
                .bookingId(request.getBookingId())
                .driverIds(request.getDriverIdsList())
                .build();

        socketService.notifyDriversForNewRide(requestDTO);
        responseObserver.onNext(RideNotificationResponse.newBuilder().setSuccess(true).build());
        responseObserver.onCompleted();
    }
}
