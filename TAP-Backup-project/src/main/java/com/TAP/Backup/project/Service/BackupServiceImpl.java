package com.TAP.Backup.project.Service;

import java.beans.BeanProperty;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.batch.BatchProperties.Jdbc;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import com.TAP.Backup.project.Entity.EmployeeEntity;
import com.TAP.Backup.project.Repository.BackupRepo;
@Service
public class BackupServiceImpl implements BackupService{
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
 private BackupRepo backupR;

 public BackupServiceImpl(BackupRepo backupR) {
	super();
	this.backupR = backupR;
}
@Override
public EmployeeEntity saveEmployee(EmployeeEntity employeeEntity) {
	return backupR.save(employeeEntity);
}
@Override
public List<EmployeeEntity> getAllEmployeeEntity() {
	return backupR.findAll();
}
@Override
public List<EmployeeEntity> findByStartDateBetween(LocalDate start, LocalDate end){
	
	/*String query = "SELECT * FROM Backup_Table WHERE Application_Name = ? AND Backup_Timestamp BETWEEN AND to_date(?,'yyyy-mm-dd')"
			+ " AND to_date(?,'yyyy-mm-dd')";
	List<EmployeeEntity> result = jdbcTemplate.query(query, BeanPropertyRowMapper.newInstance(EmployeeEntity.class)
			,application_Name,start,end);*/
	
   return backupR.findByTimestampBetween(start,end);
  }
}
