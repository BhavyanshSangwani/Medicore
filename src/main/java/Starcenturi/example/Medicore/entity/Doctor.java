package Starcenturi.example.Medicore.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "doctors")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Doctor {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "doctor_seq"
    )
    @SequenceGenerator(
        name = "doctor_seq",
        sequenceName = "doctor_sequence",
        allocationSize = 1
    )
    @Column(name = "doc_id")
    private Long docId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "contact_no", length = 15)
    private String contactNo;

    @Column(name = "specialization")
    private String specialization;

    // mappedBy must match field name in Patient entity
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("doctor")
    private List<Patient> patients;

    // getters & setters
    public Long getDocId() { return docId; }
    public void setDocId(Long docId) { this.docId = docId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public List<Patient> getPatients() { return patients; }
    public void setPatients(List<Patient> patients) { this.patients = patients; }
}