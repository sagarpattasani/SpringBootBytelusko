package com.sagar.BatchProcessingApp.config;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.data.RepositoryItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.LineMapper;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.infrastructure.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.infrastructure.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import com.sagar.BatchProcessingApp.dao.ICostumerRepo;
import com.sagar.BatchProcessingApp.model.Costumer;

@Configuration//"This class contains bean definitions."
public class BatchConfig {
	@Autowired
	private ICostumerRepo repo;
	@Autowired
	private JobRepository jobRepo;
	
	//Spring Batch stores job information like,Job started,Job completed,Job failed,Step execution,Restart informationjobRepo;
	
	@Autowired
	private PlatformTransactionManager transactionManager;
	//Transaction Manager handles Commit,Rollback,Database Transaction
	
	
	//item reader 
	@Bean
	public FlatFileItemReader<Costumer> itemReader(){
		
		FlatFileItemReader<Costumer> reader=new  FlatFileItemReader<>(lineMapper());// reader from csv file
		reader.setResource(new FileSystemResource("src/main/resources/users_data_1500-1.csv"));//csv file location
		reader.setName("csv-Reader");//identification use
		reader.setLinesToSkip(1);
		/*
		 Suppose CSV
   id,name,email
   1,Sagar,a@gmail.com
   2,Ram,b@gmail.com
   
   id,name,email should not read read from  1,Sagar,a@gmail.com
		 */
		reader.setLineMapper(lineMapper());
		
		/*
		Converts each CSV line into a Costumer object using the LineMapper
	   ex1:-  1,Sagar,sagar@gmail.com,22,Cuttack,50000->
	    1
		Sagar
		sagar@gmail.com
		22
		Cuttack
		50000
		
		
		
		*/
		
		return reader;
		
		
		
	}

	private LineMapper<Costumer> lineMapper() {
		DefaultLineMapper<Costumer> lineMapper= new DefaultLineMapper<Costumer>();
		DelimitedLineTokenizer tokenizer= new DelimitedLineTokenizer();
		tokenizer.setDelimiter(",");//Specifies comma (,) as the field separator in the CSV file.
		tokenizer.setStrict(false);// means if some line the missing the data ignore it
		tokenizer.setNames("id", "name", "email", "age", "city","salary");// read the what is in csv file 

	    BeanWrapperFieldSetMapper<Costumer> beanWrapper = new BeanWrapperFieldSetMapper<>();
	    beanWrapper.setTargetType(Costumer.class);//These two lines are responsible for mapping the CSV fields to a Costumer object.

	    lineMapper.setLineTokenizer(tokenizer);
	    lineMapper.setFieldSetMapper(beanWrapper);


	    return lineMapper;
	}
//item processer -> Processes each item before writing (e.g., validate, transform, or filter data).
	@Bean
	public CostumerProcesser processCxData() {
	    return new CostumerProcesser();
	}
	
	//item writer -> Writes the processed items to the target destination (e.g., database or file).

	@Bean
	public RepositoryItemWriter<Costumer> itemWriter() {
	    RepositoryItemWriter<Costumer> writer = new RepositoryItemWriter<Costumer>(repo);
	    writer.setRepository(repo);
	    writer.setMethodName("save");
	    return writer;
	}
	//step ->  Defines a batch step by combining the reader, processor, and writer.

	@Bean
	public Step step() {
	    return new StepBuilder("step-1", jobRepo)
	            .<Costumer, Costumer>chunk(10)
	            .reader(itemReader())
	            .processor(processCxData())
	            .writer(itemWriter())
	            .build();
	}
	
	//job ->  Defines the complete batch job by executing one or more steps.

	@Bean
	public Job job() {
	    return new JobBuilder("customer-import", jobRepo)
	            .start(step())
	            .build();
	}
	

	/*
	  CSV File
   │
   ▼
ItemReader
(Read data)
   │
   ▼
ItemProcessor
(Process/Validate/Transform)
   │
   ▼
ItemWriter
(Save to Database)
   │
   ▼
Step
(Executes Reader → Processor → Writer)
   │
   ▼
Job
(Runs the complete batch process)
	 */

}
