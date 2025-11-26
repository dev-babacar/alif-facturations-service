package net.atos.alif.configBatch;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import org.springframework.batch.core.JobExecution;

@Slf4j
@Component
public class FactureScheduler {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job job;

    @Autowired
    @Qualifier("taskExecutor")
    private TaskExecutor taskExecutor;

    @Scheduled(cron = "0 0/30 * * * ?")
    public void runFactureJob() {
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("JobID", String.valueOf(System.currentTimeMillis()))
                    .toJobParameters();

            // Exécutez le job à l'aide du ThreadPoolTaskExecutor
            taskExecutor.execute(() -> {
                try {
                    JobExecution jobExecution = jobLauncher.run(job, jobParameters);
                    if (jobExecution.getStatus().isUnsuccessful()) {
                        // Gérer les erreurs si nécessaire
                        log.error("Le job s'est terminé avec un statut d'échec : " + jobExecution.getExitStatus().getExitDescription());
                    }
                } catch (Exception e) {
                    // Gérer les exceptions
                    log.error("Erreur lors de l'exécution du job : " + e.getMessage(), e);
                }
            });
        } catch (Exception e) {
            // Gérer les exceptions
            log.error("Erreur lors de la planification du job : " + e.getMessage(), e);
        }
    }
}
