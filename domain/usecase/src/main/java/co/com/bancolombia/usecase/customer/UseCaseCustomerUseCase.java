package co.com.bancolombia.usecase.customer;

import co.com.bancolombia.model.customer.Customer;
import co.com.bancolombia.model.customer.gateways.ICustomerRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class UseCaseCustomerUseCase {

    private final ICustomerRepository  customerRepository;

    public Mono<Customer> findById(String id) {
        return customerRepository.findById(id);
    }

     public Mono<Customer> register(Customer customer) {
        return customerRepository.register(customer);
     }

     public Flux<Customer> findAll() {
         return customerRepository.findAll();
     }

}



