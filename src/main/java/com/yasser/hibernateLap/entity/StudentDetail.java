package com.yasser.hibernateLap.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
public class StudentDetail {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String address;
	private String phone;
	private String email;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "student_id")
	@ToString.Exclude
	private Student student;

	public void addStudent(Student student) {
		if (student == null || this.student == student) {
			return;
		}

		setStudent(student);
	}

	public void removeStudent(Student student) {
		if (student == null || this.student != student) {
			return;
		}

		setStudent(null);
	}

	public void setStudent(Student student) {
		if (this.student == student) {
			return;
		}

		Student previousStudent = this.student;
		if (previousStudent != null) {
			this.student = null;
			if (previousStudent.getStudentDetail() == this) {
				previousStudent.setStudentDetail(null);
			}
		}

		if (student == null) {
			return;
		}

		StudentDetail previousDetail = student.getStudentDetail();
		if (previousDetail != null && previousDetail != this) {
			student.setStudentDetail(null);
		}

		this.student = student;
		if (student.getStudentDetail() != this) {
			student.setStudentDetail(this);
		}
	}
}
