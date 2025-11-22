package org.example.springbatch.config;

import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import org.example.springbatch.dto.Customer2RequestDto;
import org.example.springbatch.model.Customer2;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class SpringBatchConfig2 {

    private final EntityManagerFactory emf;

    @Bean
    public FlatFileItemReader<Customer2RequestDto> reader2() {
        return new FlatFileItemReaderBuilder<Customer2RequestDto>()
                .name("CsvReader")
                .resource(new FileSystemResource("src/main/resources/customers2_10000.csv"))
                .linesToSkip(1)
                .lineMapper(lineMapper())
                .build();
    }

    private LineMapper<Customer2RequestDto> lineMapper() {
        DefaultLineMapper<Customer2RequestDto> lineMapper = new DefaultLineMapper<>();

        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setDelimiter(",");
        //the dto is constructed according to the fields in csv file
        tokenizer.setNames("fullName", "contactInfo", "address", "dateOfBirth", "annualIncome", "isActive", "signupSource");

        BeanWrapperFieldSetMapper<Customer2RequestDto> mapper = new BeanWrapperFieldSetMapper<>();
        mapper.setTargetType(Customer2RequestDto.class);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(mapper);
        return lineMapper;
    }

    @Bean
    public CustomerProcessor2 processor2() {
        return new CustomerProcessor2();
    }

    @Bean
    public JpaItemWriter<Customer2> writer2() {
        JpaItemWriter<Customer2> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(emf);
        return writer;
    }

    @Bean
    public Step importCustomer2Step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("importCustomer2Step", jobRepository)
                .<Customer2RequestDto, Customer2>chunk(40, transactionManager)
                .reader(reader2())
                .processor(processor2())
                .writer(writer2())
                .taskExecutor(taskExecutor2())
                .build();
    }

    @Bean
    public Job importCustomer2Job(JobRepository jobRepository, Step importCustomer2Step) {
        return new JobBuilder("importCustomer2Job", jobRepository)
                .start(importCustomer2Step)
                .build();
    }

    @Bean
    public TaskExecutor taskExecutor2() {
        SimpleAsyncTaskExecutor executor = new SimpleAsyncTaskExecutor();
        executor.setConcurrencyLimit(10);
        return executor;
    }
}
