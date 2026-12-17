package com.farid.springboot.cruddemo.service;


@Service
public class EmployeeServiceImpl extends EmployeeService {

    private EmployeeDAO employeeDAO;

    @Autowired
    public  EmployeeServiceImpl(EmployeeDAO theEmployeeDAO) {

        employeeDAO = theEmployeeDAO;
    }

    @Override
    public List<Employee> findAll() {

        return employeeDAO.findAll();
    }

    @Override
    public Employee findById(int theId) {
       return employeeDAO.findById(theId);
    }

    @Transactional
    @Override
    public Employee save(Employee theEmployee) {

        return employeeDAO.save(theEmployee);
    }

    @Transactional
    @Override
    public void deleteById(int theId) {

        employeeDAO.deleteById(theId);
    }

}