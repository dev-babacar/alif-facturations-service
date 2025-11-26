package net.atos.alif.configBatch;

import net.atos.alif.entities.FactureEntity;
import net.atos.alif.repository.FactureRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaItemWriterBuilder;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;

import javax.persistence.EntityManagerFactory;

@Configuration
@EnableBatchProcessing
public class BatchConfiguration {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Autowired
    private FactureRepository factureRepository;

    @Bean
    public JpaPagingItemReader<FactureEntity> reader(EntityManagerFactory entityManagerFactory) {
        return new JpaPagingItemReaderBuilder<FactureEntity>()
                .name("FactureItemReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("SELECT f FROM FactureEntity f WHERE f.dateEcheance < CURRENT_DATE")
                .pageSize(10)
                .build();
    }

    @Bean
    public FactureItemProcessor processor() {
        return new FactureItemProcessor();
    }

    @Bean
    public JpaItemWriter<FactureEntity> writer(EntityManagerFactory entityManagerFactory) {
        return new JpaItemWriterBuilder<FactureEntity>()
                .entityManagerFactory(entityManagerFactory)
                .build();
    }

    @Bean
    public Step step1(JpaPagingItemReader<FactureEntity> reader, JpaItemWriter<FactureEntity> writer) {
        return stepBuilderFactory.get("facture-step")
                .<FactureEntity, FactureEntity>chunk(10)
                .reader(reader)
                .processor(processor())
                .writer(writer)
                .build();
    }

    @Bean
    public Job factureJob(Step step1) {
        return jobBuilderFactory.get("factureJob")
                .flow(step1)
                .end()
                .build();
    }

    @Bean
    public TaskExecutor taskExecutor() {
        SimpleAsyncTaskExecutor taskExecutor = new SimpleAsyncTaskExecutor();
        taskExecutor.setConcurrencyLimit(5); // Réglez le nombre de threads en fonction de vos besoins
        return taskExecutor;
    }
}
