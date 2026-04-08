package TxnApplication1.batch;

//package TxnApplication.batch;

//import TxnApplication.entity.TxnOutbox;
//import TxnApplication.entity.TxnStaging;
import TxnApplication1.entity.TxnOutbox;
import TxnApplication1.entity.TxnStaging;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.*;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    private final EntityManagerFactory emf;
    private final PlatformTransactionManager transactionManager;
    private final SyncProcessor processor;

    public BatchConfig(EntityManagerFactory emf,
                       PlatformTransactionManager transactionManager,
                       SyncProcessor processor) {
        this.emf = emf;
        this.transactionManager = transactionManager;
        this.processor = processor;
    }

    // 🔹 Reader
    @Bean
    public JpaPagingItemReader<TxnStaging> reader() {
        JpaPagingItemReader<TxnStaging> reader = new JpaPagingItemReader<>();
        reader.setEntityManagerFactory(emf);
        reader.setQueryString("SELECT t FROM TxnStaging t");
        reader.setPageSize(10);
        return reader;
    }

    // 🔹 Writer
    @Bean
    public JpaItemWriter<TxnOutbox> writer() {
        JpaItemWriter<TxnOutbox> writer = new JpaItemWriter<>();
        writer.setEntityManagerFactory(emf);
        return writer;
    }

    // 🔹 Step
    @Bean
    public Step step(JobRepository jobRepository) {
        return new StepBuilder("step", jobRepository)
                .<TxnStaging, TxnOutbox>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor)
                .writer(writer())
                .build();
    }

    // 🔹 Job
    @Bean
    public Job job(JobRepository jobRepository, Step step) {
        return new JobBuilder("txn-job", jobRepository)
                .start(step)
                .build();
    }

}