package com.cg.repository;


import org.springframework.data.mongodb.repository.MongoRepository;

import org.springframework.stereotype.Repository;

import com.cg.models.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, Integer> {

    
    Employee findByEmpId(int id);

   Employee findByName(String name);
   
}
