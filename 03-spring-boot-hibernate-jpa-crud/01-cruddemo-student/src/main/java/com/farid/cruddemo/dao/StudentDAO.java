package com.farid.cruddemo.dao;


public interface StudentDAO {

    void save(Sduent theStudent);

    Student findById(Integer id);

    List<Student> findAll();

    List<Student> findByLastName(String theLastName);

    void update(Student theStudent);
    
    void delete(Integer id);

    int deleteAll();

}