package org.example.springbatch.config;

import org.example.springbatch.dto.CustomerRequestDto;
import org.example.springbatch.model.Customer;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class CustomerProcessor implements ItemProcessor<CustomerRequestDto, Customer> {
    @Override
    public Customer process(CustomerRequestDto customerRequestDto) throws Exception {
        Customer customer = new Customer();
        customer.setName(customerRequestDto.getName());
        customer.setPhone(customerRequestDto.getPhone());
        customer.setEmail(customerRequestDto.getEmail());
        return customer;
    }
}
