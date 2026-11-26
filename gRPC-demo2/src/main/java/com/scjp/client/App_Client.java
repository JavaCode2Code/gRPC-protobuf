package com.scjp.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import com.proto.app.GreetingRequest;
import com.proto.app.GreetingResponse;
import com.proto.app.GreetingServiceGrpc;

public class App_Client {

    private static void doGreet(ManagedChannel channel) {
        System.out.println("Enter DoGreet");
        GreetingServiceGrpc.GreetingServiceBlockingStub stub= GreetingServiceGrpc.newBlockingStub(channel);
   GreetingResponse response=stub.greet(GreetingRequest.newBuilder().setFirstName("ScjpJava").build());
        System.out.println("Greeting: "+response.getResult());

    }
    public static void main(String[] args) {
        if(args.length==0){
            System.out.println("Need one argument");
            return;
        }

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        switch(args[0]){
            case "greet":doGreet(channel);
                break;
                default:
                    System.out.println("keyword Invalid");

        }
        try {
            String name = args.length > 0 ? args[0] : "World";
            GreetingServiceGrpc.GreetingServiceBlockingStub stub =
                    GreetingServiceGrpc.newBlockingStub(channel);
            GreetingRequest request = GreetingRequest.newBuilder()
                    .setFirstName(name)
                    .build();
            GreetingResponse response = stub.greet(request);

            System.out.println(response.getResult());
        } finally {
            channel.shutdownNow();
        }

    }
}
