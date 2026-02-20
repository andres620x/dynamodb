package co.com.bancolombia.api;

import co.com.bancolombia.model.customer.Customer;
import co.com.bancolombia.usecase.customer.UseCaseCustomerUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
private  final UseCaseCustomerUseCase useCaseCustomerUseCase;


    public Mono<ServerResponse> listenGETAllCustomers(ServerRequest serverRequest) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(useCaseCustomerUseCase.findAll(), Customer.class);


    }


    public Mono<ServerResponse> listenGETCustomer(ServerRequest serverRequest) {
        String id = serverRequest.queryParam("id").orElse("123");
        return useCaseCustomerUseCase.findById(id)
                .flatMap(customer -> ServerResponse.ok().bodyValue(customer));
    }

    public Mono<ServerResponse> listenGETRegister(ServerRequest serverRequest) {
        String id = serverRequest.queryParam("id").orElse("456");
        var customer = Customer.builder()
                .id(id)
                .email("other@yopmail.com").build();

        return useCaseCustomerUseCase.register(customer)
                .flatMap(cust -> ServerResponse.ok().bodyValue(cust));
    }
}
