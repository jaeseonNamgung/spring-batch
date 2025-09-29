package com.example.batch.config;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@RequiredArgsConstructor
@Configuration
public class JobExecutionConfig {

  @Bean
  public Job batchJobExecution(JobRepository jobRepository, Step stepExecution1, Step stepExecution2) {
    return new JobBuilder("JobExecution", jobRepository)
        .start(stepExecution1)
        .next(stepExecution2)
        .build();
  }

  @Bean
  public Step stepExecution1(JobRepository jobRepository, PlatformTransactionManager transactionManager, final Job job) {
    return new StepBuilder("step1", jobRepository)
        .tasklet((contribution, chunkContext) -> {
          System.out.println("step1 has executed");
          return RepeatStatus.FINISHED;
        }, transactionManager).build();
  }

  @Bean
  public Step stepExecution2(JobRepository jobRepository, PlatformTransactionManager transactionManager, final Job job) {
    return new StepBuilder("step2", jobRepository)
        .tasklet((contribution, chunkContext) -> {
          System.out.println("step2 has executed");
          return RepeatStatus.FINISHED;
        }, transactionManager).build();
  }
}
