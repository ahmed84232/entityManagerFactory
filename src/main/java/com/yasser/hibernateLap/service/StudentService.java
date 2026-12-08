//package com.yasser.hibernateLap.service;
//
//import com.yasser.hibernateLap.entity.Student;
//import com.yasser.hibernateLap.entityManager.EntityManagerFactoryImpl;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.EntityTransaction;
//import jakarta.persistence.Persistence;
//import org.springframework.stereotype.Service;
//
//@Service
//public class StudentService {
//
////	EntityManagerFactory emf = Persistence.createEntityManagerFactory("lap");
////	EntityManager em = emf.createEntityManager();
////	EntityTransaction tx = em.getTransaction();
//
//	private EntityManagerFactoryImpl em;
//
//	public StudentService(EntityManagerFactoryImpl em) {
//		this.em = em;
//	}
//
//	public void saveStudent(String name, int age) {
//
//		Student student = new Student();
//		student.setName(name);
//		student.setAge(age);
//
//		em.getTx().begin();
//        em.getEntityManager().persist(student);
//		em.getTx().commit();
//
//		getStudent(student.getId());
//	}
//
//	public Student getStudent(int id) {
//		return em.getEntityManager().find(Student.class, id);
//	}
//
//	public void deleteStudent(int id) {
//		Student student = em.getEntityManager().find(Student.class, id);
//		if  (student == null) {
//			System.out.println("Student with id " + id + " not found");
//			return;
//		}
//		em.getEntityManager().remove(student);
//		System.out.println("Student with id " + id + " deleted");
//
//	}
//
//}
