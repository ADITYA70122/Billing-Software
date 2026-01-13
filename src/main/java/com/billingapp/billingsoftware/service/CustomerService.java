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

    //1-> add
    public void addCustomer(Customer customer){
        cRepository.addCustomer(customer);
    }

    //2-. findCustomerByID
    public Customer findCustomerById(Long customerId){
        return cRepository.findCustomerById(customerId);
    }

    //3-> get all
    public List<Customer> findAllCustomers()
    {
        return cRepository.findAllCustomers();
    }

    //4-> update
    public Customer updateCustomer(Long customerId, String address, String email, String phone)
    {
      return cRepository.updateCustomer(customerId,address,email,phone);
    }

    //5-> delete
    public void deleteCustomer(Long customerId)
    {
        cRepository.deleteCustomerByID(customerId);
    }

}
