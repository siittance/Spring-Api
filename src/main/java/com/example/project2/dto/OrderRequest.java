package com.example.project2.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class OrderRequest {
    @NotBlank(message = "Адрес доставки не может быть пустым")
    @Size(max = 200, message = "Адрес доставки не должен превышать 200 символов")
    private String deliveryAddress;

    @Size(max = 500, message = "Комментарий не должен превышать 500 символов")
    private String comment;

    @NotEmpty(message = "Список товаров не может быть пустым")
    @Valid
    private List<OrderItemRequest> items;

    public OrderRequest() {
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}

