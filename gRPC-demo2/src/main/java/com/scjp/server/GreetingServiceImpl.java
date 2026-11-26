package com.scjp.server;

import com.proto.app.GreetingRequest;
import com.proto.app.GreetingResponse;
import com.proto.app.GreetingServiceGrpc;
import io.grpc.stub.StreamObserver;

public class GreetingServiceImpl extends GreetingServiceGrpc.GreetingServiceImplBase {
    @Override
    public void greet(GreetingRequest request, StreamObserver<GreetingResponse> responseObserver) {
        String name = request.getFirstName();
        GreetingResponse response = GreetingResponse.newBuilder()
                .setResult("Hello " + name)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
