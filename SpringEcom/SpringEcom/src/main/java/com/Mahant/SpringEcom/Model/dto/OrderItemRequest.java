package com.Mahant.SpringEcom.Model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
