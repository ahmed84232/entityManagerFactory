package com.yasser.hibernateLap.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "course")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "student_id")
	@ToString.Exclude
	private Student student;

	public void addStudent(Student student) {
		if (this.student == student) {
			return;
		}

		Student previousStudent = this.student;
		this.student = student;

		if (previousStudent != null) {
			previousStudent.removeCourse(this);
		}

		if (student != null && !student.getCourses().contains(this)) {
			student.addCourse(this);
		}
	}

}
