package in.FilterDemo.demo.service;


import in.FilterDemo.demo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void register(Student student){

        System.out.println(student.getName());
        System.out.println(student.getEmail());

        try{
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
