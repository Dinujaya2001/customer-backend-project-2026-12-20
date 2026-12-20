package edu.icet.service;

import edu.icet.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    List<CustomerDto> getAll();
    boolean addCustomer(CustomerDto customerDto);
    boolean updateCustomer(Integer id);
    boolean deleteCustomer(Integer id);
    CustomerDto searchById(Integer id);
    List<CustomerDto> searchByName(String name);

}
