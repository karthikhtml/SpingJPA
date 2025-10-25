package com.demo.JPAPractice;

import com.demo.JPAPractice.Entity.Address;
import com.demo.JPAPractice.Entity.Student;
import com.demo.JPAPractice.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class JpaPracticeApplication implements CommandLineRunner {

	public static void main(String[] args) {
        SpringApplication.run(JpaPracticeApplication.class, args);


	}
    @Autowired
    StudentRepo studentRepo;
    @Override
    public void run(String... args) throws Exception {

        Address a1 = new Address("123 Main Street", "New York", "10001");
        Address a2 = new Address("456 Park Avenue", "Los Angeles", "90001");
        Address a3 = new Address("789 Elm Road", "Chicago", "60601");
        Address a4 = new Address("321 Maple Drive", "Houston", "77001");
        Address a5 = new Address("654 Pine Street", "San Francisco", "94101");

        Student s1 = new Student("Alice Johnson", "alice.johnson@example.com",a1);
        Student s2 = new Student("Bob Smith", "bob.smith@example.com",a2);
        Student s3 = new Student("Catherine Brown", "catherine.brown@example.com",a3);
        Student s4 = new Student("David Miller", "david.miller@example.com",a4);
        Student s5 = new Student("Emily Davis", "emily.davis@example.com",a5);

              //Create single entity
       // studentRepo.save(s1);
              //Create multiple entity
       // studentRepo.saveAll(List.of(s2,s3,s4,s5));
            //Read single entity
         // Optional<Student> student = studentRepo.findById(1L);
          // System.out.println(student);
            //Read all entity
           //List<Student>  listOfStudents = studentRepo.findAll();
       // System.out.println(listOfStudents);
           //Update the entity
//        Optional<Student> optionalStudent = studentRepo.findById(1L);
//        if (optionalStudent.isPresent()) {
//            Student s = optionalStudent.get();
//            s.setName("Karthik");
//            s.setEmail("karthik@gmail.com");
//            s.getAddress().setStreet("Local St");
//            s.getAddress().setCity("Chennai");
//            s.getAddress().setPostalCode("600001");
//
//            studentRepo.save(s);
//            System.out.println(" Student updated successfully!");
//        } else {
//            System.out.println(" Student not found!");
//        }
//        System.out.println(optionalStudent);


        // Delete entity
//        Optional<Student> optionalStudent = studentRepo.findById(1L);
//        if(optionalStudent.isPresent()){
//            studentRepo.delete(optionalStudent.get());
//            System.out.println(" Student deleted successfully ");
//        }else {
//            System.out.println(" Student not found!");
//        }







    }
}
