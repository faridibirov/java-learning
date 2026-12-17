package com.farid.springboot.cruddemo.rest;


@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeSerivce;
    private JsonMapper jsonMapper;

    @Autowired
    public EmployeeRestController( EmployeeService theEmployeeSerivce, JsonMapper theJsonMapper) {
        employeeSerivce = theEmployeeSerivce;
        jsonMapper = theJsonMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeSerivce.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId) {
       Employee theEmployee = employeeSerivce.findById(employeeId);

       if(theEmployee==null){
            throw new RuntimeException("Employee id not found - " + employeeId);
       }
       return theEmployee;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee) {

        theEmployee.setId(0);
        Employee dbEmployee = employeeSerivce.save(theEmployee);
        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee) {

        Employee dbEmployee = employeeSerivce.save(theEmployee);

        return dbEmployee;
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload) {

        Employee tempEmployee = employeeSerivce.findById(employeeId);

        if (tempEmployee ==null) {
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        if(patchPayload.containsKey("id")) {
            throw new RuntimeException("Employee id not allowed in request body - " + employeeId);
        }

        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee, patchPayload);

        Employee dbEmployee = employeeSerivce.save(patchedEmployee);

        return dbEmployee;
    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {
        
        Employee tempEmployee = employeeSerivce.findById(employeeId);

        if (tempEmployee ==null) {
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        employeeSerivce.deleteById(employeeId);

        return "Deleted employee id - " + employeeId;
    }

}