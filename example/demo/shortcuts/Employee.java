package com.example.demo.shortcuts;

public class Employee {

//	Department
//	Branch
//	Designation
	
	
	private String Department;
	
	private String branch;
	
	private String designation;
	
	@autowired
	private EmployeeRepo employeeRepo;
	
	           public Employee CreateEmpDetail(Department department,Branch branch,Designation designation) {
	        	    
	        	   return empdetail employeeRepo.save(department,branch,designation);
	        	            
	        	         
	           }
	           @autowired
	           private EmployeeService employeeservice;
	           
	           @Postmapping
	           public ResponseEntity<Employee> createEmpDetail(@RequestBody Department department,
	        		 @RequestBody Branch branch,@RequestBody Designation designation);
	           
	         Employee savedEmployee=  employeeservice.createEmpDetail(department,branch,designation);
	         
	         return new ResponseEntity<>(savedEmployee,httpStatusCode.CREATED);
	           
	           
	            
	         
	         List<Employee> getAllEmployee(){
	        	 
	        	 return employeeRepo.findAll();
	         }
	         
	         @Getmapping
	         public ResponseEntity<Employee> getAllEmployee(){
	        	  
	        	 List<Employee> newemp=employeeservice.getAllEmployee();
	        	 
	        	 
	        	 return new ResponseEntity<>(newemp,httpStatus.Ok);
	        	 
	        	 
	         }
	         
	         
	         
	        		   )
	
	
}
