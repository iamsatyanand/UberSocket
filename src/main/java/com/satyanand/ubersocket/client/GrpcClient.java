package com.satyanand.ubersocket.client;

import com.example.Uber.RideAcceptanceRequest;
import com.example.Uber.RideAcceptanceResponse;
import com.example.Uber.RideServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GrpcClient {

    @Value("${grpc.server.port:9090}")
    private int grpcServerPort;

    @Value("${grpc.server.host:localhost}")
    private String grpcServerHost;

    private ManagedChannel channel;

    private RideServiceGrpc.RideServiceBlockingStub rideServiceStub;

    @PostConstruct
    public void init(){
        channel = ManagedChannelBuilder
                .forAddress(grpcServerHost,grpcServerPort)
                .usePlaintext()
                .build();

        rideServiceStub = RideServiceGrpc.newBlockingStub(channel);
    }

    public boolean acceptRide(Integer driverId, Integer bookingId){
        RideAcceptanceRequest request = RideAcceptanceRequest
                .newBuilder()
                .setBookingId(bookingId)
                .setDriverId(driverId)
                .build();

        RideAcceptanceResponse response = rideServiceStub.acceptRide(request);

        return response.getSuccess();
    }



}
