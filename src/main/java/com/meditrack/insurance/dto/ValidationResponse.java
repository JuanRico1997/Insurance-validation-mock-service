package com.meditrack.insurance.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO: Respuesta de validación de cobertura de seguro
 */
@Schema(description = "Respuesta de validación de cobertura")
public class ValidationResponse {

    @Schema(description = "Si la cobertura fue aprobada", example = "true")
    private boolean approved;

    @Schema(description = "Porcentaje de cobertura del seguro", example = "85")
    private int coveragePercentage;

    @Schema(description = "Monto que debe pagar el paciente (copago)", example = "22500")
    private BigDecimal copayAmount;

    @Schema(description = "Monto que cubre el seguro", example = "127500")
    private BigDecimal coveredAmount;

    @Schema(description = "Costo total del servicio", example = "150000")
    private BigDecimal totalCost;

    @Schema(description = "Mensaje o razón de la decisión", example = "Cobertura aprobada según plan CONTRIBUTIVO")
    private String message;

    @Schema(description = "Código de autorización del seguro", example = "AUTH-2024-001234")
    private String authorizationCode;

    @Schema(description = "Fecha y hora de la validación")
    private LocalDateTime validationDate;

    // Constructores
    public ValidationResponse() {
    }

    public ValidationResponse(boolean approved, int coveragePercentage, BigDecimal copayAmount,
                              BigDecimal coveredAmount, BigDecimal totalCost, String message,
                              String authorizationCode, LocalDateTime validationDate) {
        this.approved = approved;
        this.coveragePercentage = coveragePercentage;
        this.copayAmount = copayAmount;
        this.coveredAmount = coveredAmount;
        this.totalCost = totalCost;
        this.message = message;
        this.authorizationCode = authorizationCode;
        this.validationDate = validationDate;
    }

    // Getters y Setters
    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public int getCoveragePercentage() {
        return coveragePercentage;
    }

    public void setCoveragePercentage(int coveragePercentage) {
        this.coveragePercentage = coveragePercentage;
    }

    public BigDecimal getCopayAmount() {
        return copayAmount;
    }

    public void setCopayAmount(BigDecimal copayAmount) {
        this.copayAmount = copayAmount;
    }

    public BigDecimal getCoveredAmount() {
        return coveredAmount;
    }

    public void setCoveredAmount(BigDecimal coveredAmount) {
        this.coveredAmount = coveredAmount;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAuthorizationCode() {
        return authorizationCode;
    }

    public void setAuthorizationCode(String authorizationCode) {
        this.authorizationCode = authorizationCode;
    }

    public LocalDateTime getValidationDate() {
        return validationDate;
    }

    public void setValidationDate(LocalDateTime validationDate) {
        this.validationDate = validationDate;
    }
}