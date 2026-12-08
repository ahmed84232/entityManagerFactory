//package com.yasser.hibernateLap.service;
//
//import com.yasser.hibernateLap.entity.Course;
//import com.yasser.hibernateLap.entityManager.EntityManagerFactoryImpl;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CourseService {
//
//		EntityManagerFactoryImpl em;
//		public CourseService(EntityManagerFactoryImpl em) {
//			this.em = em;
//		}
//
//		public void saveCourse(String name) {
//
//			Course course = new Course();
//			course.setName(name);
//			em.getTx().begin();
//			em.getEntityManager().persist(course);
//			em.getTx().commit();
//		}
//
//		public Course getCourse(int id) {
//			return em.getEntityManager().find(Course.class, id);
//		}
//
//		public void deleteCourse(int id) {
//			Course course = em.getEntityManager().find(Course.class, id);
//			if  (course == null) {
//				System.out.println("Course with id " + id + " not found");
//				return;
//			}
//
//			em.getEntityManager().remove(course);
//			System.out.println("Course with id " + id + " deleted");
//		}
//}
