package com.studentEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.Generated;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "StudentInfo")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false, length = 20)
	private String name;

	@Column(unique = true)
	private String email;

	@Column(nullable = false)
	private int age;

	@Column(nullable = false, length = 30)
	private String course;

	@Column(name = "Mobile_Number", unique = true, length = 10, nullable = false)
	private long mobNo;

	@Column(nullable = false)
	private String gender;

	@Column(nullable = false)
	private LocalDate Dob;

	@Column(nullable = false)
	private LocalDate admissionDate;

	@Column(length = 70)
	private String city;

	@Column(length = 6)
	private int pinCode;

	private double percentage;

	private boolean isActive;

//	private byte profileImage;

//	private LocalDateTime createdAt;
//	private LocalDateTime updatedAt;
//	private String website;

	@Column(unique = true)
	private int rollNo;

//	private String remarks;

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(String name, String email, int age, String course, long mobNo, String gender, LocalDate dob,
			LocalDate admissionDate, String city, int pinCode, double percentage, boolean isActive, int rollNo) {
		super();

		this.name = name;
		this.email = email;
		this.age = age;
		this.course = course;
		this.mobNo = mobNo;
		this.gender = gender;
		this.Dob = dob;
		this.admissionDate = admissionDate;
		this.city = city;
		this.pinCode = pinCode;
		this.percentage = percentage;
		this.isActive = isActive;
//		this.profileImage = profileImage;
//		this.createdAt = createdAt;
//		this.updatedAt = updatedAt;
//		this.website = website;
		this.rollNo = rollNo;
//		this.remarks = remarks;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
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

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public long getMobNo() {
		return mobNo;
	}

	public void setMobNo(long mobNo) {
		this.mobNo = mobNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDob() {
		return Dob;
	}

	public void setDob(LocalDate dob) {
		Dob = dob;
	}

	public LocalDate getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(LocalDate admissionDate) {
		this.admissionDate = admissionDate;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getPinCode() {
		return pinCode;
	}

	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", age=" + age + ", course=" + course
				+ ", mobNo=" + mobNo + ", gender=" + gender + ", Dob=" + Dob + ", admissionDate=" + admissionDate
				+ ", city=" + city + ", pinCode=" + pinCode + ", percentage=" + percentage + ", isActive=" + isActive
				+ ", rollNo=" + rollNo + "]";
	}

//	public byte getProfileImage() {
//		return profileImage;
//	}
//
//	public void setProfileImage(byte profileImage) {
//		this.profileImage = profileImage;
//	}
//
//	public LocalDateTime getCreatedAt() {
//		return createdAt;
//	}
//
//	public void setCreatedAt(LocalDateTime createdAt) {
//		this.createdAt = createdAt;
//	}
//
//	public LocalDateTime getUpdatedAt() {
//		return updatedAt;
//	}
//
//	public void setUpdatedAt(LocalDateTime updatedAt) {
//		this.updatedAt = updatedAt;
//	}
//
//	public String getWebsite() {
//		return website;
//	}
//
//	public void setWebsite(String website) {
//		this.website = website;
//	}
//
	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
//
//	public String getRemarks() {
//		return remarks;
//	}
//
//	public void setRemarks(String remarks) {
//		this.remarks = remarks;
//	}

}
