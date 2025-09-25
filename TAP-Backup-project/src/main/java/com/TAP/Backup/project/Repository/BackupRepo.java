package com.TAP.Backup.project.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.TAP.Backup.project.Entity.EmployeeEntity;

@Repository
public interface BackupRepo extends JpaRepository<EmployeeEntity, Integer>{
	
	@Query(value = "SELECT * FROM Backup_Table WHERE  Backup_Timestamp BETWEEN :start AND :end", nativeQuery = true)
	List<EmployeeEntity> findByTimestampBetween(
	    @Param("start") LocalDate start,
	    @Param("end") LocalDate end
	);

}
