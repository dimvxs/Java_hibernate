package com.dimvxs.list;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepo extends JpaRepository<Student, Long> {
	
	 @Query("SELECT s FROM Student s JOIN s.courses c WHERE c.name = :courseName")
	    List<Student> findStudentsByCourseName(@Param("courseName") String courseName);
	 
	 @Query(
	 "SELECT c.name, COUNT(s.id) " + 
	 "FROM Student s JOIN s.courses c " +
	 "WHERE c.id = :courseId " +
	 "GROUP BY c.name"
			 )
	   List<Object[]> getCountOfStudentsInCourse(@Param("courseId") Long courseId);
}