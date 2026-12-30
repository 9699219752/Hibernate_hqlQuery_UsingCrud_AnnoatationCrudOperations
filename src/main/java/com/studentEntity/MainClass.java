
package com.studentEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class MainClass {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);

		SessionFactory sf = cfg.buildSessionFactory();

		int choice;

		do {

			System.out.println("\n===== STUDENT CRUD OPERATIONS =====");
			System.out.println("1. Insert Student");
			System.out.println("2. Display All Students");
			System.out.println("3. Search Student By ID");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");

			System.out.print("Enter Your Choice: ");
			choice = Integer.parseInt(sc.nextLine());

			if (choice == 6) {
				System.out.println("Thank You!");
				break;
			}

			Session ss = sf.openSession();
			Transaction tr = ss.beginTransaction();

			try {

				switch (choice) {

				// INSERT STUDENT
				case 1:

					System.out.print("Enter Name: ");
					String name = sc.nextLine();

					System.out.print("Enter Email: ");
					String email = sc.nextLine();

					System.out.print("Enter Age: ");
					int age = Integer.parseInt(sc.nextLine());

					System.out.print("Enter Course: ");
					String course = sc.nextLine();

					System.out.print("Enter Mobile Number: ");
					long mobNo = Long.parseLong(sc.nextLine());

					System.out.print("Enter Gender: ");
					String gender = sc.nextLine();

					System.out.print("Enter DOB (yyyy-MM-dd): ");
					LocalDate dob = LocalDate.parse(sc.nextLine());

					System.out.print("Enter Admission Date (yyyy-MM-dd): ");
					LocalDate admissionDate = LocalDate.parse(sc.nextLine());

					System.out.print("Enter City: ");
					String city = sc.nextLine();

					System.out.print("Enter Pincode: ");
					int pinCode = Integer.parseInt(sc.nextLine());

					System.out.print("Enter Percentage: ");
					double percentage = Double.parseDouble(sc.nextLine());

					System.out.print("Enter Active Status (true/false): ");
					boolean isActive = Boolean.parseBoolean(sc.nextLine());

					System.out.print("Enter Roll Number: ");
					int rollNo = Integer.parseInt(sc.nextLine());

					Student s = new Student(name, email, age, course, mobNo, gender, dob, admissionDate, city, pinCode,
							percentage, isActive, rollNo);

					ss.persist(s);

					tr.commit();

					System.out.println("Student Inserted Successfully!");

					break;

				// DISPLAY ALL STUDENTS
				case 2:

					Query<Student> q = ss.createQuery("from Student", Student.class);

					List<Student> students = q.getResultList();

					for (Student s1 : students) {
						System.out.println(s1);
					}

					tr.commit();

					break;

				// SEARCH STUDENT BY ID
				case 3:

					System.out.print("Enter Student ID: ");
					int id = Integer.parseInt(sc.nextLine());

					Query<Student> q1 = ss.createQuery("from Student where id = :id", Student.class);

					q1.setParameter("id", id);

					Student s1 = q1.uniqueResult();

					if (s1 != null) {
						System.out.println(s1);
					} else {
						System.out.println("Student Not Found!");
					}

					tr.commit();

					break;

				// UPDATE STUDENT
				case 4:

					System.out.print("Enter Student ID: ");
					int updateId = Integer.parseInt(sc.nextLine());

					System.out.print("Enter New Course: ");
					String newCourse = sc.nextLine();

					System.out.print("Enter New Percentage: ");
					double newPercentage = Double.parseDouble(sc.nextLine());

					MutationQuery mq = ss.createMutationQuery(
							"update Student set course = :course, percentage = :percentage where id = :id");

					mq.setParameter("course", newCourse);
					mq.setParameter("percentage", newPercentage);
					mq.setParameter("id", updateId);

					int updateCount = mq.executeUpdate();

					tr.commit();

					if (updateCount > 0) {
						System.out.println("Student Updated Successfully!");
					} else {
						System.out.println("Student Not Found!");
					}

					break;

				// DELETE STUDENT
				case 5:

					System.out.print("Enter Student ID: ");
					int deleteId = Integer.parseInt(sc.nextLine());

					MutationQuery mq1 = ss.createMutationQuery("delete from Student where id = :id");

					mq1.setParameter("id", deleteId);

					int deleteCount = mq1.executeUpdate();

					tr.commit();

					if (deleteCount > 0) {
						System.out.println("Student Deleted Successfully!");
					} else {
						System.out.println("Student Not Found!");
					}

					break;

				default:

					System.out.println("Invalid Choice!");
					tr.rollback();

					break;

				}

			} catch (Exception e) {

				if (tr.isActive()) {
					tr.rollback();
				}

				e.printStackTrace();

			} finally {

				ss.close();

			}

		} while (true);

		sf.close();
		sc.close();

	}
}
