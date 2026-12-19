package com.pizzaku.kitchen.dto;

import com.pizzaku.kitchen.entity.TicketStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Kitchen ticket")
public class TicketResponse {
    private Long id;
    private Long orderId;
    private String dishName;
    private Integer quantity;
    private TicketStatus status;
    private LocalDateTime createdAt;
}