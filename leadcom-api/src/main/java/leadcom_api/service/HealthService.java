package leadcom_api.service;


import leadcom_api.dto.response.HealthBasicResponse.HealthStatus;
import leadcom_api.dto.response.HealthBasicResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Slf4j
@Service
public class HealthService {

    /**
     * Realiza un health check básico.
     * Simplemente verifica que la aplicación Spring Boot esté corriendo.
     *
     * @return HealthBasicResponse con status UP y timestamp actual
     */
    public HealthBasicResponse getBasicHealth() {
        log.debug("Performing basic health check");

        return HealthBasicResponse.builder()
                .status(HealthStatus.UP)
                .timestamp(Instant.now())
                .build();
    }
}

