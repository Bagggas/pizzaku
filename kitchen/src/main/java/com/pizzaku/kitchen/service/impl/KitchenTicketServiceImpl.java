package com.pizzaku.kitchen.service.impl;

import com.pizzaku.kitchen.dto.CreateTicketRequest;
import com.pizzaku.kitchen.dto.TicketResponse;
import com.pizzaku.kitchen.entity.KitchenTicket;
import com.pizzaku.kitchen.entity.TicketStatus;
import com.pizzaku.kitchen.mapper.KitchenTicketMapper;
import com.pizzaku.kitchen.repository.KitchenTicketRepository;
import com.pizzaku.kitchen.service.KitchenTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class KitchenTicketServiceImpl implements KitchenTicketService {

    private static final int MAX_QUANTITY = 50;

    private final KitchenTicketRepository kitchenTicketRepository;
    private final KitchenTicketMapper kitchenTicketMapper;

    @Override
    public TicketResponse create(CreateTicketRequest request) {
        validate(request);
        return kitchenTicketMapper.toResponse(kitchenTicketRepository.save(kitchenTicketMapper.toEntity(request)));
    }

    @Override
    public List<TicketResponse> createBulk(List<CreateTicketRequest> requests) {
        return requests.stream()
                .map(request -> {
                    validate(request);
                    return kitchenTicketRepository.save(kitchenTicketMapper.toEntity(request));
                })
                .map(kitchenTicketMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TicketResponse> findByOrderId(Long orderId) {
        return kitchenTicketRepository.findByOrderId(orderId).stream()
                .map(kitchenTicketMapper::toResponse)
                .toList();
    }

    @Override
    public TicketResponse updateStatus(Long id, TicketStatus status) {
        KitchenTicket ticket = kitchenTicketRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ticket not found: " + id));
        ticket.setStatus(status);
        return kitchenTicketMapper.toResponse(ticket);
    }

    private void validate(CreateTicketRequest request) {
        if (request.getQuantity() > MAX_QUANTITY) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "exceed max purchase");
        }
    }
}