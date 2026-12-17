package com.farid.springboot.cruddemo.service;


@Service
public class EmployeeServiceImpl extends EmployeeService {

    private EmployeeRepository employeeRepository;

    @Autowired
    public  EmployeeServiceImpl(EmployeeRepository theEmployeeRepository) {

        employeeRepository = theEmployeeRepository;
    }

    @Override
    public List<Employee> findAll() {

        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int theId) {
       Optional<Employee> result =  employeeRepository.findById(theId);

       Employee theEmployee = null;
       if(result.isPresent()) {
        theEmployee = result.get();
       }
       else {
        throw new RuntimeException("Did not find employee id - " + theId)
       }
       return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {

        return employeeRepository.save(theEmployee);
    }

    @Override
    public void deleteById(int theId) {

        employeeRepository.deleteById(theId);
    }

}