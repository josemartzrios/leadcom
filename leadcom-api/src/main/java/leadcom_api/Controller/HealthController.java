package leadcom_api.Controller;



import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import leadcom_api.dto.response.HealthBasicResponse;
import leadcom_api.service.HealthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
@Tag(name = "Health", description = "Health checks y status")
public class HealthController {

    private final HealthService healthService;

    @GetMapping
    @Operation(
            summary = "Health check básico",
            description = """
            Endpoint público para verificar si la API está respondiendo.
            Ideal para load balancers, Kubernetes liveness probes y monitoreo básico.
            
            **No expone información sensible** del sistema.
            ¿Está vivo el servidor?
            """
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "API funcionando correctamente",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = HealthBasicResponse.class),
                            examples = {
                                    @ExampleObject(
                                            name = "healthy",
                                            summary = "Sistema saludable",
                                            value = """
                            {
                              "status": "UP",
                              "timestamp": "2024-12-10T10:30:00Z"
                            }
                            """
                                    ),
                                    @ExampleObject(
                                            name = "degraded",
                                            summary = "Sistema degradado (funcional pero con problemas)",
                                            value = """
                            {
                              "status": "DEGRADED",
                              "timestamp": "2024-12-10T10:30:00Z"
                            }
                            """
                                    )
                            }
                    )
            ),
            @ApiResponse(
                    responseCode = "503",
                    description = "Servicio no disponible",
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = HealthBasicResponse.class),
                            examples = @ExampleObject(
                                    value = """
                        {
                          "status": "DOWN",
                          "timestamp": "2024-12-10T10:30:00Z"
                        }
                        """
                            )
                    )
            )
    })
    public ResponseEntity<HealthBasicResponse> getHealth() {
        HealthBasicResponse health = healthService.getBasicHealth();
        return ResponseEntity.ok(health);
    }
}
