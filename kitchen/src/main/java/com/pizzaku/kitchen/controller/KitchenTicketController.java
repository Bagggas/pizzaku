package com.pizzaku.kitchen.controller;

import com.pizzaku.kitchen.dto.CreateTicketRequest;
import com.pizzaku.kitchen.dto.TicketResponse;
import com.pizzaku.kitchen.entity.TicketStatus;
import com.pizzaku.kitchen.service.KitchenTicketService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class KitchenTicketController {

    private final KitchenTicketService kitchenTicketService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponse create(@Valid @RequestBody CreateTicketRequest request) {
        return kitchenTicketService.create(request);
    }

    @GetMapping("/order/{orderId}")
    public List<TicketResponse> findByOrder(@PathVariable Long orderId) {
        return kitchenTicketService.findByOrderId(orderId);
    }

    @PatchMapping("/{id}/status")
    public TicketResponse updateStatus(@PathVariable Long id,
                                       @RequestParam TicketStatus status) {
        return kitchenTicketService.updateStatus(id, status);
    }

    @PostMapping("/bulk")
    @ResponseStatus(HttpStatus.CREATED)
    public List<TicketResponse> createBulk(@RequestBody List<@Valid CreateTicketRequest> requests) {
        return kitchenTicketService.createBulk(requests);
    }
}