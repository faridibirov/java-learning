package com.farid.demo.rest;


@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> theStudents;

    @PostConstruct
    public void loadData() {
        theStudents = new ArrayList<>();

        theStudents.add(new Student("Elon", "Musk"));
        theStudents.add(new Student("Bill", "Gates"));
        theStudents.add(new Student("Jeff", "Bezos"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return theStudents;
    }


    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {
        
        if((studentId>=theStudents.size())|| (studentId<0))
        {
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }

        return theStudents.get(studentId);
    }

   

}