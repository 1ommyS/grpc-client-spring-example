package com.example.demo.grpc;

import com.example.demo.greeter.GreeterGrpc;

import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.ImportGrpcClients;

/**
 * НАСТРОЙКА + СОЗДАНИЕ gRPC-клиента (рекомендуемый способ в Spring Boot 4 / Spring gRPC).
 *
 * <p>{@code @ImportGrpcClients} сам создаёт бин нужного stub-класса и привязывает его
 * к именованному каналу. После этого stub можно инжектить как обычный бин
 * (см. {@link GreeterClient}).</p>
 *
 * <ul>
 *   <li>{@code target = "local"} — имя канала из application.yaml
 *       ({@code spring.grpc.client.channel.local.target}). Можно указать и прямой
 *       адрес, например {@code target = "static://localhost:9090"}, но имя канала
 *       предпочтительнее.</li>
 *   <li>{@code types = ...BlockingStub.class} — какой(ие) stub создать.
 *       Бывают также {@code ...Stub} (async) и {@code ...FutureStub}.</li>
 * </ul>
 *
 * <p>АЛЬТЕРНАТИВА — ручное создание через {@code GrpcChannelFactory}
 * (если нужен полный контроль над каналом). Тогда {@code @ImportGrpcClients} не нужен:</p>
 *
 * <pre>{@code
 * @Bean
 * GreeterGrpc.GreeterBlockingStub greeterStub(GrpcChannelFactory channels) {
 *     // "local" — имя канала из application.yaml; можно и "localhost:9090".
 *     ManagedChannel channel = channels.createChannel("local");
 *     return GreeterGrpc.newBlockingStub(channel);
 * }
 *
 * // с кастомизацией канала:
 * @Bean
 * GreeterGrpc.GreeterBlockingStub greeterStub(GrpcChannelFactory channels) {
 *     ChannelBuilderOptions opts = ChannelBuilderOptions.defaults()
 *             .withCustomizer((name, builder) -> builder.disableRetry());
 *     return GreeterGrpc.newBlockingStub(channels.createChannel("local", opts));
 * }
 * }</pre>
 */
@Configuration
@ImportGrpcClients(target = "local", types = GreeterGrpc.GreeterBlockingStub.class)
public class GrpcClientConfig {
}
