package Starcenturi.example.Medicore.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
@Entity
@Table(name = "patients")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) 
public class Patient {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "patient_seq"
    )
    @SequenceGenerator(
        name = "patient_seq",
        sequenceName = "patient_sequence",
        allocationSize = 1
    )
    @Column(name = "patient_id")
    private Long id;

    @Column(nullable = false)
    private String name;

    private String gender;

    private Integer age;   // ✔ wrapper, not primitive

    @Column(name = "contact_number", length = 15)
    private String contactNumber;

    @Column(unique = true)
    private String email;

    private String address;

    @Column(name = "blood_group")
    private String bloodGroup;

    private String status;

    @Column(name = "registration_date")
    private LocalDate registrationDate;  // ✔ correct type

    // 🔗 Many Patients → One Doctor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    @JsonIgnoreProperties({"patients"})
    private Doctor doctor;

    // 🧾 Prescriptions
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("patient")
    private List<Prescreption> prescreptions;

    // 📅 Appointments
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("patient")
    private List<Appointment> appointments;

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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public List<Prescreption> getPrescreptions() {
		return prescreptions;
	}

	public void setPrescreptions(List<Prescreption> prescreptions) {
		this.prescreptions = prescreptions;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}

    // getters & setters
}