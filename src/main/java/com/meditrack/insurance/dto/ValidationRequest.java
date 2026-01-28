package com.meditrack.insurance.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * DTO: Request para validar cobertura de seguro
 */
@Schema(description = "Solicitud de validación de cobertura de seguro")
public class ValidationRequest {

    @Schema(description = "Número de documento del paciente", example = "1234567890", required = true)
    @NotBlank(message = "El número de documento es obligatorio")
    private String patientDocumentNumber;

    @Schema(description = "Tipo de afiliación", example = "CONTRIBUTIVO", required = true)
    @NotBlank(message = "El tipo de afiliación es obligatorio")
    private String affiliationType;

    @Schema(description = "Tipo de servicio solicitado", example = "CONSULTA", required = true)
    @NotBlank(message = "El tipo de servicio es obligatorio")
    private String serviceType;

    @Schema(description = "Costo estimado del servicio", example = "150000", required = true)
    @NotNull(message = "El costo estimado es obligatorio")
    @Positive(message = "El costo estimado debe ser positivo")
    private BigDecimal estimatedCost;

    // Constructores
    public ValidationRequest() {
    }

    public ValidationRequest(String patientDocumentNumber, String affiliationType,
                             String serviceType, BigDecimal estimatedCost) {
        this.patientDocumentNumber = patientDocumentNumber;
        this.affiliationType = affiliationType;
        this.serviceType = serviceType;
        this.estimatedCost = estimatedCost;
    }

    // Getters y Setters
    public String getPatientDocumentNumber() {
        return patientDocumentNumber;
    }

    public void setPatientDocumentNumber(String patientDocumentNumber) {
        this.patientDocumentNumber = patientDocumentNumber;
    }

    public String getAffiliationType() {
        return affiliationType;
    }

    public void setAffiliationType(String affiliationType) {
        this.affiliationType = affiliationType;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public BigDecimal getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(BigDecimal estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
}