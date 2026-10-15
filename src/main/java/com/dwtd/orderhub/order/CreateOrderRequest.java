package com.dwtd.orderhub.order;

import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
    
    @Valid 
    @NotEmpty(message = "Item list don't be a empty") 
    List<OrderItemRequest> items
) {

    public record OrderItemRequest(
        @NotNull(message = "ProductId is required")
        Long productId,

        @NotBlank(message = "ProductName is reqired")
        String productName,

        @Min(value = 1, message = "Quantity don't be less 1")
        int quantity,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price should be more 0.01")
        BigDecimal price
    ) {}
}
