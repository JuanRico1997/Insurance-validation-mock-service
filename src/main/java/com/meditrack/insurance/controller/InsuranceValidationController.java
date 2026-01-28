package com.meditrack.insurance.controller;

import com.meditrack.insurance.dto.ValidationRequest;
import com.meditrack.insurance.dto.ValidationResponse;
import com.meditrack.insurance.service.InsuranceValidationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller REST: Validación de Seguros
 * Endpoint público (sin autenticación - servicio interno)
 */
@RestController
@RequestMapping("/api/insurance")
@Tag(name = "Insurance Validation", description = "Endpoints de validación de cobertura de seguros")
public class InsuranceValidationController {

    private final InsuranceValidationService validationService;

    public InsuranceValidationController(InsuranceValidationService validationService) {
        this.validationService = validationService;
    }

    /**
     * POST /api/insurance/validate
     * Valida la cobertura de un servicio médico
     */
    @PostMapping("/validate")
    @Operation(
            summary = "Validar cobertura de seguro",
            description = "Valida si un servicio médico tiene cobertura según el plan del paciente y retorna el porcentaje de cobertura y copago"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Validación exitosa",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ValidationResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content
            )
    })
    public ResponseEntity<ValidationResponse> validateCoverage(
            @Valid @RequestBody ValidationRequest request) {

        ValidationResponse response = validationService.validateCoverage(request);

        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/insurance/health
     * Health check del servicio
     */
    @GetMapping("/health")
    @Operation(
            summary = "Health check",
            description = "Verifica que el servicio de validación esté funcionando"
    )
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Insurance Validation Service is running!");
    }
}