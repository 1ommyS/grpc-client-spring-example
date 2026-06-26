package com.example.demo.grpc;

import com.example.demo.greeter.GreeterGrpc;
import com.example.demo.greeter.HelloReply;
import com.example.demo.greeter.HelloRequest;

import org.springframework.stereotype.Component;

/**
 * ИНЪЕКЦИЯ + ВЫЗОВ gRPC-клиента.
 *
 * <p>Stub-бин {@link GreeterGrpc.GreeterBlockingStub} создан декларацией
 * {@code @ImportGrpcClients} в {@link GrpcClientConfig} и инжектится через
 * конструктор как любой другой Spring-бин.</p>
 */
@Component
public class GreeterClient {

    private final GreeterGrpc.GreeterBlockingStub greeterStub;

    // Инъекция через конструктор (предпочтительный способ в Spring).
    public GreeterClient(GreeterGrpc.GreeterBlockingStub greeterStub) {
        this.greeterStub = greeterStub;
    }

    /**
     * Унарный вызов SayHello.
     *
     * @param name имя для приветствия
     * @return текст ответа сервера
     */
    public String sayHello(String name) {
        HelloRequest request = HelloRequest.newBuilder()
                .setName(name)
                .build();

        // Блокирующий вызов: ждём ответ синхронно.
        HelloReply reply = greeterStub.sayHello(request);

        return reply.getMessage();
    }
}
