package com.pizzaku.kitchen.mapper;

import com.pizzaku.kitchen.dto.CreateTicketRequest;
import com.pizzaku.kitchen.dto.TicketResponse;
import com.pizzaku.kitchen.entity.KitchenTicket;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface KitchenTicketMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    KitchenTicket toEntity(CreateTicketRequest request);

    TicketResponse toResponse(KitchenTicket entity);
}