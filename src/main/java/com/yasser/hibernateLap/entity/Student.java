package com.yasser.hibernateLap.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "student")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private int age;

	@OneToOne(
			mappedBy = "student",
			cascade = CascadeType.ALL,
			fetch = FetchType.LAZY
	)
	private StudentDetail studentDetail;

	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Course> courses = new ArrayList<>();

	public void addCourse(Course course) {
		if (course == null || courses.contains(course)) {
			return;
		}

		courses.add(course);

		if (course.getStudent() != this) {
			course.setStudent(this);
		}
	}

	public void removeCourse(Course course) {
		if (course == null || !courses.contains(course)) {
			return;
		}

		courses.remove(course);

		if (course.getStudent() == this) {
			course.setStudent(null);
		}
	}

	public void setStudentDetail(StudentDetail studentDetail) {
		if (this.studentDetail == studentDetail) {
			return;
		}

		StudentDetail previousDetail = this.studentDetail;
		if (previousDetail != null) {
			this.studentDetail = null;
			if (previousDetail.getStudent() == this) {
				previousDetail.setStudent(null);
			}
		}

		if (studentDetail == null) {
			return;
		}

		Student previousStudent = studentDetail.getStudent();
		if (previousStudent != null && previousStudent != this) {
			previousStudent.setStudentDetail(null);
		}

		this.studentDetail = studentDetail;
		if (studentDetail.getStudent() != this) {
			studentDetail.setStudent(this);
		}
	}

}