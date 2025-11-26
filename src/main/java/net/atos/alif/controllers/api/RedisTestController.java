package net.atos.alif.controllers.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@Slf4j
public class RedisTestController {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/redis")
    public ResponseEntity<Map<String, Object>> testRedis() {
        try {
            String testKey = "test:alif:facture:" + System.currentTimeMillis();
            String testValue = "Redis fonctionne pour les factures !";

            // Test écriture avec expiration
            redisTemplate.opsForValue().set(testKey, testValue, Duration.ofMinutes(1));

            // Test lecture
            String result = (String) redisTemplate.opsForValue().get(testKey);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "SUCCESS");
            response.put("message", "Redis connecté et fonctionnel !");
            response.put("testKey", testKey);
            response.put("testResult", result);
            response.put("timestamp", LocalDateTime.now());

            log.info("✅ Test Redis réussi - Key: {} - Value: {}", testKey, result);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "ERROR");
            errorResponse.put("message", "Erreur Redis : " + e.getMessage());
            errorResponse.put("timestamp", LocalDateTime.now());

            log.error("❌ Erreur test Redis : {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/redis/info")
    public ResponseEntity<Map<String, Object>> infoRedis() {
        Map<String, Object> info = new HashMap<>();
        try {
            info.put("redisConfigured", redisTemplate != null);
            info.put("connectionFactory", redisTemplate.getConnectionFactory() != null);
            info.put("service", "alif-facturations-service");
            info.put("port", "8091");
            info.put("timestamp", LocalDateTime.now());

            return ResponseEntity.ok(info);
        } catch (Exception e) {
            info.put("error", e.getMessage());
            return ResponseEntity.status(500).body(info);
        }
    }
}