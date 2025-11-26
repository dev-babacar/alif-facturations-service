package net.atos.alif.session;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.FactureCreationSessionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.UUID;

@Service
@Slf4j
public class FactureSessionService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String SESSION_PREFIX = "facture_creation:";
    private static final Duration SESSION_TIMEOUT = Duration.ofHours(2);

    // ✅ ObjectMapper configuré pour LocalDateTime
    private final ObjectMapper objectMapper;

    public FactureSessionService() {
        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    public String creerNouvelleSession() {
        String sessionId = UUID.randomUUID().toString();
        FactureCreationSessionDTO session = new FactureCreationSessionDTO();
        session.setSessionId(sessionId);
        session.setEtapeCourante("ETAPE_1");
        session.setDateCreation(LocalDateTime.now());
        session.setDerniereModification(LocalDateTime.now());

        sauvegarderSession(sessionId, session);
        log.info("✅ Nouvelle session de création de facture : {}", sessionId);
        return sessionId;
    }

    public void sauvegarderSession(String sessionId, FactureCreationSessionDTO session) {
        String key = SESSION_PREFIX + sessionId;
        session.setDerniereModification(LocalDateTime.now());

        try {
            redisTemplate.opsForValue().set(key, session, SESSION_TIMEOUT);
            log.debug("✅ Session sauvegardée : {} - Étape : {}", sessionId, session.getEtapeCourante());
        } catch (Exception e) {
            log.error("❌ Erreur sauvegarde session {} : {}", sessionId, e.getMessage());
            throw e;
        }
    }

    public FactureCreationSessionDTO recupererSession(String sessionId) {
        String key = SESSION_PREFIX + sessionId;

        try {
            Object sessionObj = redisTemplate.opsForValue().get(key);

            if (sessionObj == null) {
                log.warn("⚠️ Session non trouvée : {}", sessionId);
                return null;
            }

            // ✅ Conversion automatique LinkedHashMap → DTO
            if (sessionObj instanceof LinkedHashMap) {
                log.debug("🔄 Conversion LinkedHashMap → FactureCreationSessionDTO pour : {}", sessionId);
                FactureCreationSessionDTO session = objectMapper.convertValue(sessionObj, FactureCreationSessionDTO.class);
                log.debug("✅ Session récupérée (convertie) : {} - Étape : {}", sessionId, session.getEtapeCourante());
                return session;
            }

            // ✅ Si déjà le bon type
            if (sessionObj instanceof FactureCreationSessionDTO) {
                FactureCreationSessionDTO session = (FactureCreationSessionDTO) sessionObj;
                log.debug("✅ Session récupérée (directe) : {} - Étape : {}", sessionId, session.getEtapeCourante());
                return session;
            }

            log.error("❌ Type d'objet inattendu pour session {} : {}", sessionId, sessionObj.getClass().getName());
            return null;

        } catch (Exception e) {
            log.error("❌ Erreur récupération session {} : {}", sessionId, e.getMessage());
            return null;
        }
    }

    public boolean sessionExiste(String sessionId) {
        String key = SESSION_PREFIX + sessionId;
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    public void supprimerSession(String sessionId) {
        String key = SESSION_PREFIX + sessionId;
        redisTemplate.delete(key);
        log.info("🗑️ Session supprimée : {}", sessionId);
    }

    public void prolongerSession(String sessionId) {
        FactureCreationSessionDTO session = recupererSession(sessionId);
        if (session != null) {
            sauvegarderSession(sessionId, session);
            log.debug("⏰ Session prolongée : {}", sessionId);
        }
    }
}