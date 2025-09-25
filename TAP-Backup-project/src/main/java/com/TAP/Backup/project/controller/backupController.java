package com.TAP.Backup.project.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.TAP.Backup.project.Entity.EmployeeEntity;
import com.TAP.Backup.project.Entity.User;
import com.TAP.Backup.project.Service.BackupService;
import com.TAP.Backup.project.Service.UserService;

@Controller
public class backupController {
@Autowired
private BackupService backupS;
@Autowired
private UserService userService;

public backupController(BackupService backupS, UserService userService) {
	super();
	this.backupS = backupS;
	this.userService = userService;
}
      //Use for ligin
@GetMapping("/")
public String Login(Model model){
	model.addAttribute("login", new User());
	return "Login";
}
@PostMapping("/loginPage")
public String postLog(@ModelAttribute("login") User user ) {
	userService.saveUser(user);
	return "redirect:/BackupDetail";
}
 
      //Use for TAP form submit
@GetMapping("/BackupDetail")
public String Register(Model model) {
	model.addAttribute("employee",new EmployeeEntity());
	return "TAP";
}
@PostMapping("/saveBackup")
public String saveEmployee(@ModelAttribute("employee") EmployeeEntity employeeEntity ) {
    System.out.println(employeeEntity);
    backupS.saveEmployee(employeeEntity);
	return "redirect:/BackupDetail";
}
 
      //Use for see the Report
@GetMapping("/register")
public String listEmployee(Model model) {
	List<EmployeeEntity> empList = backupS.getAllEmployeeEntity();
	model.addAttribute("employee", empList);
	return "Report";
}

     //Use for put the date and see the BackupReport
@GetMapping("/Br")
public String chooseBy() {
	return "BackupReport";
}
@PostMapping("/backupReport")
public String fetchData(
		                @RequestParam ("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate start,
		                @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
		                Model model) {
	List<EmployeeEntity> empList = backupS.findByStartDateBetween(start ,end );
	model.addAttribute("data", empList);
    return "BackupReport";
}

}
