package edu.icet.service;

import edu.icet.dto.CustomerDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceImpl implements CustomerService {
    @Override
    public List<CustomerDto> getAll() {
        return List.of();
    }

    @Override
    public boolean addCustomer(CustomerDto customerDto) {
        return false;
    }

    @Override
    public boolean updateCustomer(CustomerDto customerDto) {
        return false;
    }

    @Override
    public boolean deleteCustomer(Integer id) {
        return false;
    }

    @Override
    public CustomerDto searchById(Integer id) {
        return null;
    }

    @Override
    public List<CustomerDto> searchByName(String name) {
        return List.of();
    }
}
