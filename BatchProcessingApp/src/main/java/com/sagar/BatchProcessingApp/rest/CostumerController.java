package com.sagar.BatchProcessingApp.rest;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class CostumerController {
	
	@Autowired
private Job job;

	@Autowired
private JobLauncher jobLauncher;
	
	
	@GetMapping("/import")
public void loadData() throws JobExecutionAlreadyRunningException, JobRestartException, JobInstanceAlreadyCompleteException, InvalidJobParametersException {
	JobParameters jobParameters = new JobParametersBuilder()
			
			.addLong("starts At", System.currentTimeMillis()).toJobParameters();
	jobLauncher.run(job, jobParameters);
	System.out.println("data loded");
}
	
	/*
 User
 │
 ▼
http://localhost:8080/import
 │
 ▼
Controller
 │
 ▼
Create JobParameters
 │
 ▼
Add Current Timestamp
 │
 ▼
Build JobParameters
 │
 ▼
JobLauncher.run(job, jobParameters)
 │
 ▼
Job Starts
 │
 ▼
Reader → Processor → Writer
 │
 ▼
Data Saved to Database
 │
 ▼
Print "data loded"
	 */


}
