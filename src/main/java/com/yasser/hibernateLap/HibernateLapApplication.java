package com.yasser.hibernateLap;

import com.yasser.hibernateLap.entity.Course;
import com.yasser.hibernateLap.entity.Student;
import com.yasser.hibernateLap.entity.StudentDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HibernateLapApplication {

	public static void main(String[] args) {

		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("lap");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();

		try {
			transaction.begin();

			// Create student
			Student student = new Student();
			student.setName("Ahmed");
			student.setAge(25);
			entityManager.persist(student);
			transaction.commit();


			// Add student detailsss
			transaction.begin();

			StudentDetail studentDetail = new StudentDetail();
			studentDetail.setAddress("27th 7amo pika street");
			studentDetail.setEmail("ahmaaa.yasse@gmail.com");
			studentDetail.setPhone("123456789");
			studentDetail.addStudent(student);
			student.setStudentDetail(studentDetail);
			entityManager.persist(studentDetail);

			transaction.commit();


			// Create 2 courses and add them to studentaaya bta3ty
			transaction.begin();

			Course course1 = new Course();
			course1.setName("Spring DAO");
			course1.addStudent(student);
			student.addCourse(course1);

			Course course2 = new Course();
			course2.setName("Hibernate");
			course2.addStudent(student);
			student.addCourse(course2);

			transaction.commit();

			entityManager.clear();

			Student savedStudent = entityManager.find(Student.class, student.getId());
			System.out.println(savedStudent);

//
//			transaction.begin();
//			savedStudent.setName("Ahmed Yasser");
//			savedStudent.setAge(26);
//			transaction.commit();

//			transaction.begin();
//			entityManager.remove(savedStudent);
//			transaction.commit();
			entityManager.close();
			entityManagerFactory.close();

		} catch (RuntimeException exception) {
			if (transaction.isActive()) {
				transaction.rollback();
			}
			throw exception;
		} finally {
			entityManager.close();
			entityManagerFactory.close();
		}
	}
}


