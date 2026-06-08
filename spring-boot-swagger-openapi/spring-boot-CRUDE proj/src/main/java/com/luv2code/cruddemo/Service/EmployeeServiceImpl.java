package com.luv2code.cruddemo.Service;

import com.luv2code.cruddemo.DAO.EmployeeDAO;
import com.luv2code.cruddemo.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    //inject EmployeeDAO
    private EmployeeDAO em;

    public EmployeeServiceImpl(EmployeeDAO em) {

        this.em = em;
    }



    @Override
    public List<Employee> findAll() {
        return em.findAll();
    }
    @Transactional
    @Override
    public Employee findById(int theId) {

        return em.findById(theId);
    }

    @Override
    public Employee save(Employee theEmployee) {

        return em.save(theEmployee);
    }
    @Transactional
    @Override
    public void deleteById(int theId) {
    em.deleteByTd(theId);
    }
}
