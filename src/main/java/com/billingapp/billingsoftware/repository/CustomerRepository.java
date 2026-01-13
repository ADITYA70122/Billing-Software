package com.billingapp.billingsoftware.repository;

import com.billingapp.billingsoftware.entity.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerRepository {
    private final JdbcTemplate jdbcTemplate;
    
    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    //1-> Add Customer 
    public Customer addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (name,address,email,phone) VALUES (?,?,?,?) ";
        
        jdbcTemplate.update(sql,
                customer.getCustomerName(),
                customer.getCustomerAddress(),
                customer.getCustomerEmail(),
                customer.getCustomerPhone());
        
        return customer;
    }
    
    //2-> Find CustomerByID
    public Customer findCustomerById(long id) {
        String sql = "SELECT * FROM customer WHERE id = ?";
        
        List<Customer> result = jdbcTemplate.query(sql, this::mapRowToCustomer, id);
        
        return result.isEmpty() ? null : result.get(0);
    }

    //3-> GET ALL
    public List<Customer> findAllCustomers() {
        String sql = "SELECT * FROM customer";
        return jdbcTemplate.query(sql, this::mapRowToCustomer);
    }

    //4-> UPDATE
    public Customer updateCustomer(Long customerId, String address, String email, String phone) {
        String sql = "UPDATE customer SET addrress = ?, email = ?, phone = ? WHERE id = ?";
        int rowsUpdated = jdbcTemplate.update(sql, address, email, phone, customerId);
        if (rowsUpdated > 0) {
            return findCustomerById(customerId);
        }
        return null;
    }

    //5-> DELETE
    public void deleteCustomerByID(Long customerId) {
        String sql = "DELETE FROM customer WHERE id = ?";
        jdbcTemplate.update(sql, customerId);
    }

    private Customer mapRowToCustomer(java.sql.ResultSet rs, int rowNum) throws java.sql.SQLException {
        Customer customer = new Customer();
        customer.setCustomerId(rs.getLong("customer_id"));
        customer.setCustomerName(rs.getString("name"));
        customer.setCustomerAddress(rs.getString("address"));
        customer.setCustomerEmail(rs.getString("email"));
        customer.setCustomerPhone(rs.getString("phone"));
        return customer;
    }


}
