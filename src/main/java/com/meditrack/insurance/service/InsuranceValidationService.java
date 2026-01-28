package com.meditrack.insurance.service;

import com.meditrack.insurance.dto.ValidationRequest;
import com.meditrack.insurance.dto.ValidationResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Servicio que simula la validación de cobertura de una aseguradora
 */
@Service
public class InsuranceValidationService {

    /**
     * Valida la cobertura de un servicio médico
     */
    public ValidationResponse validateCoverage(ValidationRequest request) {

        // 1. Determinar el porcentaje de cobertura según el tipo de afiliación y servicio
        int coveragePercentage = calculateCoveragePercentage(
                request.getAffiliationType(),
                request.getServiceType()
        );

        // 2. Calcular montos
        BigDecimal totalCost = request.getEstimatedCost();
        BigDecimal coveredAmount = totalCost
                .multiply(BigDecimal.valueOf(coveragePercentage))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal copayAmount = totalCost.subtract(coveredAmount);

        // 3. Determinar si se aprueba
        boolean approved = coveragePercentage >= 50; // Mínimo 50% de cobertura

        // 4. Generar mensaje
        String message = approved
                ? String.format("Cobertura aprobada según plan %s para servicio %s",
                request.getAffiliationType(), request.getServiceType())
                : "Cobertura insuficiente para el servicio solicitado";

        // 5. Generar código de autorización
        String authCode = approved
                ? "AUTH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
                : null;

        // 6. Crear la respuesta
        ValidationResponse response = new ValidationResponse();
        response.setApproved(approved);
        response.setCoveragePercentage(coveragePercentage);
        response.setCopayAmount(copayAmount);
        response.setCoveredAmount(coveredAmount);
        response.setTotalCost(totalCost);
        response.setMessage(message);
        response.setAuthorizationCode(authCode);
        response.setValidationDate(LocalDateTime.now());

        // Log
        System.out.println("Validación procesada: " + request.getPatientDocumentNumber() +
                " - Aprobada: " + approved + " - Cobertura: " + coveragePercentage + "%");

        return response;
    }

    /**
     * Calcula el porcentaje de cobertura según afiliación y tipo de servicio
     */
    private int calculateCoveragePercentage(String affiliationType, String serviceType) {

        // Lógica de negocio simulada
        switch (affiliationType.toUpperCase()) {
            case "CONTRIBUTIVO":
                return switch (serviceType.toUpperCase()) {
                    case "CONSULTA" -> 80;
                    case "PROCEDIMIENTO" -> 85;
                    case "CIRUGIA" -> 90;
                    default -> 70;
                };

            case "SUBSIDIADO":
                return switch (serviceType.toUpperCase()) {
                    case "CONSULTA" -> 95;
                    case "PROCEDIMIENTO" -> 95;
                    case "CIRUGIA" -> 95;
                    default -> 90;
                };

            case "ESPECIAL":
                return switch (serviceType.toUpperCase()) {
                    case "CONSULTA" -> 90;
                    case "PROCEDIMIENTO" -> 90;
                    case "CIRUGIA" -> 92;
                    default -> 85;
                };

            default:
                return 50; // Cobertura mínima por defecto
        }
    }
}