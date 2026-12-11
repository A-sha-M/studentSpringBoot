package com.example.sp3dependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    public Student insert(Student student)
    {
        return studentRepository.save(student);  //student object contain student id,name,branch,age
    }

    public List<Student> insertMany(List<Student> student) {
        return studentRepository.saveAll(student);
    }

    public List<Student> fetch()
    {
        return studentRepository.findAll();
    }

    public Student fetchbyid(Integer id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student update(Integer id,Student student)
    {
        Student student1=studentRepository.findById(id).orElse(null);
        if(student1 != null)
        {
            student1.setAge(student.getAge());
            student1.setBranch(student.getBranch());
            student1.setName(student.getName());
            return studentRepository.save(student1);
        }
        return null;
    }

    public String delete(Integer id) {
        if(studentRepository.existsById(id))   //existById will checks the is existing
        {
            studentRepository.deleteById(id);
            return "Data deleted successfully";
        }
        return null;
    }
}
