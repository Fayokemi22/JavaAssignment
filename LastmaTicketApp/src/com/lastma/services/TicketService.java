package com.lastma.services;

import com.lastma.dtos.requests.TicketRequestDto;
import com.lastma.dtos.requests.UpdateTicketRequestDto;
import com.lastma.dtos.response.TicketResponseDto;
import com.lastma.dtos.response.UpdateTicketResponseDto;

public interface TicketService {
    TicketResponseDto issueTicket(TicketRequestDto request);

    UpdateTicketResponseDto updateTicket(UpdateTicketRequestDto request, String id);

    TicketResponseDto viewTicket(String id);
}
