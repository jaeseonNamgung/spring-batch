package com.example.batch.application;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@RequiredArgsConstructor
@Component
public class JobParameterTest implements ApplicationRunner {

  private final JobLauncher jobLauncher;
  private final Job batchJobExecution;

  @Override
  public void run(final ApplicationArguments args) throws Exception {
    JobParameters jobParameters = new JobParametersBuilder().addString("name", "user1").toJobParameters();

    jobLauncher.run(batchJobExecution, jobParameters);
  }
}
