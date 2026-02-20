package co.com.bancolombia.model.customer.gateways;

import co.com.bancolombia.model.customer.Customer;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface ICustomerRepository {


    Flux<Customer> findAll();

    Mono<List<Customer /*domain model*/>> getEntityBySomeKeys(String partitionKey, String sortKey);

    Mono<List<Customer /*domain model*/>> getEntityBySomeKeysByIndex(String partitionKey, String sortKey);

    Mono<Customer> findById(String id);

    Mono<Customer> register(Customer customer);

}
