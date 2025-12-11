package com.dimvxs.list;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    @PersistenceContext
    private EntityManager entityManager;
    
    
    @Transactional(readOnly = true)
    public Course findById(Long id) {
    			return courseRepository.findById(id)
			
    					.orElseThrow(() -> new EntityNotFoundException("Курс с ID " + id + " не найден"));
    }
    
    
    @Transactional(readOnly = true)
    public List<Course> findAll() {
		return courseRepository.findAll();
	}

    
     @Transactional
     public void saveCourse(String title, List<Student> students) {
		 var newCourse = new Course();
		 newCourse.setName(title);
		 for (Student student : students) {
			 entityManager.merge(student); 
			 newCourse.setStudent(student);
		 }
		 courseRepository.save(newCourse);
	 }
    
     
     @Transactional
     public void addCourse(String title) {
		 var newCourse = new Course();
		 newCourse.setName(title);
		 courseRepository.save(newCourse);
	 }

     @Transactional
     public void updateCourse(Long id, String name, List<Student> students) {
    	 		 var course = findById(id);
		 course.setName(name);
		 course.getStudents().clear();
		 for (Student student : students) {
			 entityManager.merge(student); 
			 course.setStudent(student);
		 }
     }

@Transactional
public void deleteCourse(Long id) {
		if (!courseRepository.existsById(id)) {
		throw new EntityNotFoundException("Курс с ID " + id + " не найден");
	}
	courseRepository.deleteById(id);
}


@Transactional
public void addCourseToStudent(Long studentId, Long courseId) {

    // 1. Находим курс
    Course course = courseRepository.findById(courseId)
            .orElseThrow(() -> new EntityNotFoundException("Курс не найден"));

    // 2. Находим студента
    Student student = entityManager.find(Student.class, studentId);
    if (student == null) {
        throw new EntityNotFoundException("Студент не найден");
    }

    // 3. Добавляем студента в курс
    course.getStudents().add(student);
}

}