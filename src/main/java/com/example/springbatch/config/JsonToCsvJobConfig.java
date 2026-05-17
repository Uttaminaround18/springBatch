package com.example.springbatch.config;


import com.example.springbatch.dto.SalesDTO;
import com.example.springbatch.listener.SalesWriterListener;
import com.example.springbatch.processor.SalesProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.json.JacksonJsonObjectReader;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.batch.item.json.builder.JsonItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class JsonToCsvJobConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;
    private final SalesProcessor salesProcessor;
    private final SalesWriterListener salesWriterListener;

    @Bean
    public Job jsonToCsvJob(Step jsonToCsvStep) {
        return new JobBuilder("jsonToCsvJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(jsonToCsvStep)
                .build();
    }

    @Bean
    public Step jsonToCsvStep(JsonItemReader<SalesDTO> salesJsonItemReader,
                              FlatFileItemWriter<SalesDTO> salesCsvWriter) {

        return new StepBuilder("jsonToCsvStep", jobRepository)
                .<SalesDTO, SalesDTO>chunk(100, transactionManager)
                .reader(salesJsonItemReader)
                .processor(salesProcessor)
                .writer(salesCsvWriter)
                .listener(salesWriterListener)
                .build();
    }

    @Bean
    @StepScope
    public JsonItemReader<SalesDTO> salesJsonItemReader(
            @Value("#{jobParameters['inputFile']}") String inputFile) {

        return new JsonItemReaderBuilder<SalesDTO>()
                .name("salesJsonItemReader")
                .resource(new FileSystemResource(inputFile))
                .jsonObjectReader(new JacksonJsonObjectReader<>(SalesDTO.class))
                .build();
    }

    @Bean
    @StepScope
    public FlatFileItemWriter<SalesDTO> salesCsvWriter(
            @Value("#{jobParameters['outputFile']}") String outputFile) {

        return new FlatFileItemWriterBuilder<SalesDTO>()
                .name("salesCsvWriter")
                .resource(new FileSystemResource(outputFile))
                .headerCallback(writer ->
                        writer.write("saleId,productId,customerId,saleDate,saleAmount,storeLocation,country")
                )
                .delimited()
                .delimiter(",")
                .names("saleId", "productId", "customerId", "saleDate", "saleAmount", "storeLocation", "country")
                .shouldDeleteIfExists(true)
                .build();
    }
}