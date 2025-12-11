package com.dimvxs.list;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {
	@Version
	private Long version;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	
	
	@ManyToMany
	@JoinTable(
				    name = "course_student",
				    joinColumns = @JoinColumn(name = "course_id"),
				    inverseJoinColumns = @JoinColumn(name = "student_id")
				    )
	private List<Student> students;



	public Course() {}

	public Course(String name, List<Student> students) {
		this.name = name;
		this.students = students;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudent(Student student) {
		this.students.add(student);
	}
}