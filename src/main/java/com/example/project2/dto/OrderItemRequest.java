package com.example.project2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class OrderItemRequest {
    @NotNull(message = "ID цветка обязателен")
    private Long flowerId;

    @NotNull(message = "Количество обязательно")
    @Min(value = 1, message = "Количество должно быть минимум 1")
    private Integer quantity;

    public OrderItemRequest() {
    }

    public OrderItemRequest(Long flowerId, Integer quantity) {
        this.flowerId = flowerId;
        this.quantity = quantity;
    }

    public Long getFlowerId() {
        return flowerId;
    }

    public void setFlowerId(Long flowerId) {
        this.flowerId = flowerId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}

