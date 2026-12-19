package com.pizzaku.kitchen.service;

import com.pizzaku.kitchen.dto.CreateTicketRequest;
import com.pizzaku.kitchen.dto.TicketResponse;
import com.pizzaku.kitchen.entity.TicketStatus;
import jakarta.validation.Valid;

import java.util.List;

public interface KitchenTicketService {

    TicketResponse create(CreateTicketRequest request);

    List<TicketResponse> findByOrderId(Long orderId);

    TicketResponse updateStatus(Long id, TicketStatus status);

    List<TicketResponse> createBulk(List<CreateTicketRequest> request);
}