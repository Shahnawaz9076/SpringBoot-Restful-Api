package in.sp.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entity.Student;
import in.sp.main.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("/create")
	public Student createStudent(@RequestBody Student st) {
	
		Student createdStudent = studentService.createStudent(st);
		
		return createdStudent;
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Student> getStudent(@PathVariable long id) {
		Student studentResponse = studentService.getStudent(id);
		if(studentResponse == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentResponse);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> getAllStudent(){
		List<Student> studentList = studentService.getAllStudent();
		
		if(studentList.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(studentList);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable long id, @RequestBody Student studentreq){
		Student studentResponse = studentService.updateStudent(id, studentreq);
		
		if(studentResponse == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentResponse);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable long id){
		Boolean isDeleted = studentService.deleteStudent(id);
		
		if(!isDeleted) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok("Reacord deleted successfully");
	}
}
