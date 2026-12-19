package com.pizzaku.kitchen.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Payload to create a kitchen ticket")
public class CreateTicketRequest {

    @Schema(description = "id order", example = "1")
    @NotNull private Long orderId;

    @Schema(description = "dish name", example = "Margherita Pizza")
    @NotBlank private String dishName;

    @Schema(description = "portion", example = "2", minimum = "1")
    @NotNull @Min(1) private Integer quantity;
}