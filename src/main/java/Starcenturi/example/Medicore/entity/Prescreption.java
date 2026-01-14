package Starcenturi.example.Medicore.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "prescriptions")
public class Prescreption {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "prescription_seq"
    )
    @SequenceGenerator(
        name = "prescription_seq",
        sequenceName = "prescription_sequence",
        allocationSize = 1
    )
    @Column(name = "pres_id")
    private Long presId;

    @Column(name = "medicine_name", nullable = false)
    private String medicineName;

    @Column(name = "dosage")
    private String dosage;

    @Column(name = "precaution")
    private String precaution;

    @Column(name = "duration")
    private String duration;

    @Column(name = "frequency")
    private String frequency;

    // PostgreSQL supports DATE natively
    @Column(name = "prescribed_date")
    private LocalDate prescribedDate;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "status")
    private String status;

    // 🔗 Many prescriptions → One patient
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    @JsonIgnoreProperties("prescreptions")
    private Patient patient;

    public Prescreption() {}

    // getters & setters
    public Long getPresId() { return presId; }
    public void setPresId(Long presId) { this.presId = presId; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getPrecaution() { return precaution; }
    public void setPrecaution(String precaution) { this.precaution = precaution; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public LocalDate getPrescribedDate() { return prescribedDate; }
    public void setPrescribedDate(LocalDate prescribedDate) {
        this.prescribedDate = prescribedDate;
    }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
}