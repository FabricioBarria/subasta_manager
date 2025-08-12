package cl.tuxpan.pruebaingreso.services;

import cl.tuxpan.pruebaingreso.repositories.ApuestaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class CleanupService {

    private final ApuestaRepository apuestaRepository;

    public CleanupService(ApuestaRepository apuestaRepository) {
        this.apuestaRepository = apuestaRepository;
    }

    // Ejecutar cada 2 minutos
    @Scheduled(fixedRate = 120000) // 120000 ms = 2 minutos
    @Transactional
    public void cleanupCorruptedBets() {
        try {
            log.info("Iniciando limpieza de apuestas corruptas...");

            int deletedCount = apuestaRepository.deleteApuestasWithSpecialCharacters();

            if (deletedCount > 0) {
                log.warn("Se eliminaron {} apuestas con caracteres especiales", deletedCount);
            } else {
                log.debug("No se encontraron apuestas con caracteres especiales");
            }

            log.info("Limpieza de apuestas completada. Eliminadas: {}", deletedCount);

        } catch (Exception e) {
            log.error("Error durante la limpieza de apuestas: {}", e.getMessage(), e);
        }
    }

    // Método alternativo usando cron expression (más legible)
    // @Scheduled(cron = "0 */2 * * * *") // Cada 2 minutos
    public void cleanupCorruptedBetsCron() {
        cleanupCorruptedBets();
    }
}
