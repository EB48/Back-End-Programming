package com.example.demo.bootstrap;

import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootStrapData implements CommandLineRunner {
    private final CustomerRepository customerRepository;

    public BootStrapData(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        if (customerRepository.count() <= 1) {
            Customer homer = new Customer();
            homer.setFirstName("Homer");
            homer.setLastName("Simpson");
            homer.setAddress("123 house st");
            homer.setPostal_code("56341");
            homer.setPhone("4568832256");

            Customer marge = new Customer();
            marge.setFirstName("Marge");
            marge.setLastName("Simpson");
            marge.setAddress("456 home st");
            marge.setPostal_code("45936");
            marge.setPhone("3469934475");

            Customer bart = new Customer();
            bart.setFirstName("Bart");
            bart.setLastName("Simpson");
            bart.setAddress("348 ave s");
            bart.setPostal_code("45937");
            bart.setPhone("5684475576");

            Customer lisa = new Customer();
            lisa.setFirstName("Lisa");
            lisa.setLastName("Simpson");
            lisa.setAddress("567 ave n");
            lisa.setPostal_code("23845");
            lisa.setPhone("6578841132");

            Customer maggie = new Customer();
            maggie.setFirstName("Maggie");
            maggie.setLastName("Simpson");
            maggie.setAddress("789 4th st");
            maggie.setPostal_code("29358");
            maggie.setPhone("2935845634");

            customerRepository.save(homer);
            customerRepository.save(marge);
            customerRepository.save(bart);
            customerRepository.save(lisa);
            customerRepository.save(maggie);
        }
    }
}
