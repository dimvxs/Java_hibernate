package com.dimvxs.list;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
	@Version
	private Long version;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;
	private String email;
	@ManyToMany(mappedBy = "students")
	private List<Course> courses;

	public Student() {}

	public Student(String name, String email) {
		this.name = name;
		this.email = email;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	public List<Course> getCourses() {
		return courses;
	}
	
	public void setCourse(Course course) {
		this.courses.add(course);
	}
}