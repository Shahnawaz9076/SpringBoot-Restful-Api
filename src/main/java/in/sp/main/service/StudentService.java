package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;
@Service
public class StudentService {
	
	@Autowired
	StudentRepository studentRepository;
	
	public Student createStudent(Student student) {
		
		Student studentResponse = studentRepository.save(student);
	
		return studentResponse;
	}
	
	public Student getStudent(long id) {
		Optional<Student> studentResponse = studentRepository.findById(id);
		
		if(studentResponse.isPresent()) {
			return studentResponse.get();
		}
		return null;
	}
	
	public List<Student> getAllStudent(){
	List<Student> studentList =	studentRepository.findAll();
	return studentList;
	}
	
	public Student updateStudent(long id, Student student) {
Optional<Student> existingStudent = studentRepository.findById(id);
		
		if(existingStudent.isEmpty()) {
			return null;
		}
		Student studentToSave = existingStudent.get();
		studentToSave.setName(student.getName());
		studentToSave.setAge(student.getAge());
		studentToSave.setEmail(student.getEmail());
		studentToSave.setId(student.getId());
		studentToSave.setRollno(student.getRollno());
		studentToSave.setSubject(student.getSubject());
		
		return studentRepository.save(studentToSave);
	}
	
	public boolean deleteStudent(long id) {
		boolean isPresent = studentRepository.existsById(id);
		
		if(!isPresent) return false;
		
		studentRepository.deleteById(id);
		
		return true;
	}
}
