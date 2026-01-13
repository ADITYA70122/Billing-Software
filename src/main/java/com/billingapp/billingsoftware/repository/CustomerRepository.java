package com.billingapp.billingsoftware.repository;

import com.billingapp.billingsoftware.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private final ArrayList<Customer> customers = new ArrayList<>();

    public List<Customer> findAll()
    {
        return customers;
    }
    public Customer findById(int id)
    {return customers.stream().filter(p->p.getCustomerId()==id).findFirst().orElse(null);}

    public  void save(Customer customer)
    {
        customers.add(customer);
    }
    public Customer updateById(int id,Customer customer)
    {
        Customer existingC = findById(id);
        if (existingC != null)
        {
            existingC.setCustomerName(customer.getCustomerName());
            existingC.setCustomerEmail(customer.getCustomerEmail());
            existingC.setCustomerAddress(customer.getCustomerAddress());
            return customer;
        }else{
            throw new RuntimeException("Customer not found");
        }

    }

}
