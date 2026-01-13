package com.billingapp.billingsoftware.controller;

import com.billingapp.billingsoftware.entity.Customer;
import com.billingapp.billingsoftware.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService cService;

    public CustomerController(CustomerService cService) {
        this.cService = cService;
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer)
    {
        cService.addCustomer(customer);
        return customer;
    }

    @GetMapping
    public List<Customer> getAllCustomers()
    {
        return cService.findAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer updateCustomer(
            @PathVariable Long id,
            @RequestParam String address,
            @RequestParam String email,
            @RequestParam String phone
            ) {
        return  cService.updateCustomer(id, address, email, phone);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id)
    {
        cService.deleteCustomer(id);
    }


}
