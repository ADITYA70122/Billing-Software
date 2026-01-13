package com.billingapp.billingsoftware.service;

import com.billingapp.billingsoftware.entity.Customer;
import com.billingapp.billingsoftware.entity.Product;
import com.billingapp.billingsoftware.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository cRepository;
    public CustomerService(CustomerRepository cRepository) {
        this.cRepository = cRepository;
    }
    public List<Customer>  getAllCustomers()
    {return cRepository.findAll();}

    public Customer addCustomer(Customer customer){
        try{
            cRepository.save(customer);
        }catch(Exception e){
            System.out.println(e);
            throw e;
        }
        return customer;
    }
    public Customer findById(int id){
        try{
            return cRepository.findById(id);
        }catch(Exception e){
            throw e;
        }
    }
    public Customer updateById(int id, Customer c) {
        Customer existingC = findById(id);

        if (existingC != null) {
            existingC.setCustomerName(c.getCustomerName());
            existingC.setCustomerEmail(c.getCustomerEmail());
            existingC.setCustomerAddress(c.getCustomerAddress());
            return existingC;
        } else {
            throw new RuntimeException("Customer not found");
        }
    }
}
