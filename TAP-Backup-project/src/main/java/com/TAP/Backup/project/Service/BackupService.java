package com.TAP.Backup.project.Service;

import java.time.LocalDate;
import java.util.List;
import com.TAP.Backup.project.Entity.EmployeeEntity;

public interface BackupService {
 EmployeeEntity saveEmployee(EmployeeEntity employeeEntity);
 List<EmployeeEntity> getAllEmployeeEntity();
 List<EmployeeEntity> findByStartDateBetween(LocalDate start, LocalDate end);
}
