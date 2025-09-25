package com.TAP.Backup.project.Entity;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Data
@Table(name = "Backup_Table")
public class EmployeeEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "Id")
private int id;
@Column(name = "Application_Name")
private String application_Name;
@Column(name = "Backup_Type")
private String backup_Type;
@Column(name = "Backup_Duration")
private int backup_Duration_in_Minutes;
@Column(name = "Backup_Frequency")
private String backup_Frequency;
@Column(name = "Tape_Drive_Loction")
private String tape_Drive_Loction;
@Column(name = "Backup_Timestamp")
private LocalDate backup_Timestamp;
@Column(name = "Network_Infrastructure")
private String network_Infrastructure;
@Column(name = "Retention_Period")
private String retention_Period;
@Column(name = "Backup_Requested_By")
private String  backup_Requested_By;
@Column(name = "Backup Taken By")
private String backup_Taken_by;
@Column(name = "Source_Server")
private String source_Server ;
@Column(name = "Status")
private String status;
@Column(name = "Discom")
private String discom;
}
