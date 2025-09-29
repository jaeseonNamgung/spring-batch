package com.example.batch.config;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.Map;

@RequiredArgsConstructor
@Configuration
public class JobParameterConfig {

  @Bean
  public Job batchJobParameter(JobRepository jobRepository, Step stepParameter1, Step stepParameter2) {
    return new JobBuilder("Job", jobRepository)
        .start(stepParameter1)
        .next(stepParameter2)
        .build();
  }

  @Bean
  public Step stepParameter1(JobRepository jobRepository, PlatformTransactionManager transactionManager, final Job job) {
    return new StepBuilder("step1", jobRepository)
        .tasklet((contribution, chunkContext) -> {

          JobParameters jobParameters = contribution.getStepExecution().getJobExecution().getJobParameters();
          jobParameters.getString("name");
          jobParameters.getLong("seq");
          jobParameters.getDate("date");
          jobParameters.getDouble("age");

          Map<String, Object> jobParameters1 = chunkContext.getStepContext().getJobParameters();
          System.out.println("step1 has executed");
          return RepeatStatus.FINISHED;
        }, transactionManager).build();
  }

  @Bean
  public Step stepParameter2(JobRepository jobRepository, PlatformTransactionManager transactionManager, final Job job) {
    return new StepBuilder("step2", jobRepository)
        .tasklet((contribution, chunkContext) -> {
          System.out.println("step2 has executed");
          throw new RuntimeException("error");
          //return RepeatStatus.FINISHED;
        }, transactionManager).build();
  }
}
