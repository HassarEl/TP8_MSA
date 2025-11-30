package ma.formations.msa.accountservice.clients;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import ma.formations.msa.accountservice.entities.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name ="CUSTOMER-SERVICE")
public class CustomerRestClient {
    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getDefaultCustomer")
    public Customer getCustomerById(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/customers")
    @CircuitBreaker(name = "customerService", fallbackMethod = "getDefaultCustomers")
    public List<Customer> getAllCustomers() {
        return null;
    }

    Customer getDefaultCustomer(Long id, Exception e){
        return Customer.builder()
                .id(id)
                .firstName("Source not available")
                .lastName("Source Not Available")
                .build();
    }
    List<Customer> getDefaultCustomers(Exception e){
        return List.of();
    }
}
