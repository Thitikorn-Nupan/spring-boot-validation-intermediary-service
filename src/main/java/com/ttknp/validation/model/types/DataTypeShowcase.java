package com.ttknp.validation.model.types;

import com.ttknp.validation.model.Status;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class DataTypeShowcase {
    private Long id;
    private String fullName;
    private Integer age;
    private Boolean isActive;
    private Character initial;
    private Long totalViews;
    private Float completionPercentage;
    private Double averageScore;
    private BigDecimal currentBalance;
    private Short monthCode;
    private LocalDate birthDate;
    private LocalDateTime lastLoginTime;
    private Instant createdAt;
    private UUID uniqueSessionId;
    private byte[] binaryData;
    private Status orderStatus;

    public DataTypeShowcase() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Character getInitial() {
        return initial;
    }

    public void setInitial(Character initial) {
        this.initial = initial;
    }

    public Long getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(Long totalViews) {
        this.totalViews = totalViews;
    }

    public Float getCompletionPercentage() {
        return completionPercentage;
    }

    public void setCompletionPercentage(Float completionPercentage) {
        this.completionPercentage = completionPercentage;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }

    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(BigDecimal currentBalance) {
        this.currentBalance = currentBalance;
    }

    public Short getMonthCode() {
        return monthCode;
    }

    public void setMonthCode(Short monthCode) {
        this.monthCode = monthCode;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public LocalDateTime getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(LocalDateTime lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public UUID getUniqueSessionId() {
        return uniqueSessionId;
    }

    public void setUniqueSessionId(UUID uniqueSessionId) {
        this.uniqueSessionId = uniqueSessionId;
    }

    public byte[] getBinaryData() {
        return binaryData;
    }

    public void setBinaryData(byte[] binaryData) {
        this.binaryData = binaryData;
    }

    public Status getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Status orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("DataTypeShowcase{");
        sb.append("id=").append(id);
        sb.append(", fullName='").append(fullName).append('\'');
        sb.append(", age=").append(age);
        sb.append(", isActive=").append(isActive);
        sb.append(", initial=").append(initial);
        sb.append(", totalViews=").append(totalViews);
        sb.append(", completionPercentage=").append(completionPercentage);
        sb.append(", averageScore=").append(averageScore);
        sb.append(", currentBalance=").append(currentBalance);
        sb.append(", monthCode=").append(monthCode);
        sb.append(", birthDate=").append(birthDate);
        sb.append(", lastLoginTime=").append(lastLoginTime);
        sb.append(", createdAt=").append(createdAt);
        sb.append(", uniqueSessionId=").append(uniqueSessionId);
        sb.append(", binaryData=");
        if (binaryData == null) sb.append("null");
        else {
            sb.append('[');
            for (int i = 0; i < binaryData.length; ++i)
                sb.append(i == 0 ? "" : ", ").append(binaryData[i]);
            sb.append(']');
        }
        sb.append(", orderStatus=").append(orderStatus);
        sb.append('}');
        return sb.toString();
    }
}
