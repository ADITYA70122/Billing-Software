package com.billingapp.billingsoftware.controller;

import com.billingapp.billingsoftware.entity.Customer;
import com.billingapp.billingsoftware.entity.Product;
import com.billingapp.billingsoftware.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService cService;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Customer>> getAllCustomers() {
        try {
            return new ResponseEntity<>(cService.getAllCustomers(), HttpStatus.OK);
        }catch(Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable int id,
            @RequestParam String Cname,
            @RequestParam String Cemail,
            @RequestParam String Caddress)
    {

        Customer c = new Customer();   // uses default constructor
        c.setCustomerName(Cname);
        c.setCustomerEmail(Cemail);
        c.setCustomerAddress(Caddress);
        Customer updatedCustomer = cService.updateById(id, c);
        return ResponseEntity.ok(updatedCustomer);
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer c) {
        return  new ResponseEntity<>(cService.addCustomer(c), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable int id) {
        try{
            return new ResponseEntity<>(cService.findById(id), HttpStatus.OK);
        }catch(Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

}
