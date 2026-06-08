package com.luv2code.cruddemo.DAO;

import com.luv2code.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{
    private EntityManager em;

    public EmployeeDAOJpaImpl(EntityManager em) {

        this.em = em;
    }

    @Override
    public List<Employee> findAll(){
//crate query
        TypedQuery<Employee> theQuery = em.createQuery("FROM Employee",Employee.class);

        //execute query and get list
        List<Employee>employees=theQuery.getResultList();


        //return the results
       return employees;
    }

    @Override
    public Employee findById(int theId) {
        Employee theEmployee=em.find(Employee.class,theId);
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        Employee dbEmployee=em.merge(theEmployee);
        return dbEmployee;
    }

    @Override
    public void deleteByTd(int theId) {
        Employee theEmployee=em.find(Employee.class,theId);
        em.remove(theEmployee);
    }

}
