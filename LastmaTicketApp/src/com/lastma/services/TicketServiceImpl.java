
package com.lastma.services;

import com.lastma.data.models.Ticket;
import com.lastma.data.repositories.TicketRepository;
import com.lastma.dtos.requests.TicketRequestDto;
import com.lastma.dtos.requests.UpdateTicketRequestDto;
import com.lastma.dtos.response.TicketResponseDto;
import com.lastma.dtos.response.UpdateTicketResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    @Override
    public TicketResponseDto issueTicket(TicketRequestDto request) {

        Ticket ticket = new Ticket();

        ticket.setTicketNumber(request.getTicketNumber());
        ticket.setVehicleId(request.getVehicleId());
        ticket.setOffenceId(request.getOffenceId());
        ticket.setOfficerId(request.getOfficerId());
        ticket.setIncidentDateTime(request.getIncidentDateTime());
        ticket.setLocation(request.getLocation());
        ticket.setDescription(request.getDescription());
        ticket.setAssessedFine(request.getAssessedFine());
        ticket.setStatus(request.getStatus());
        ticket.setIssuedAt(LocalDateTime.now());

        repository.save(ticket);

        TicketResponseDto response = new TicketResponseDto();
        response.setId(ticket.getId());
        response.setTicketNumber(ticket.getTicketNumber());
        response.setVehicleId(ticket.getVehicleId());
        response.setOffenceId(ticket.getOffenceId());
        response.setOfficerId(ticket.getOfficerId());
        response.setIncidentDateTime(ticket.getIncidentDateTime());
        response.setLocation(ticket.getLocation());
        response.setDescription(ticket.getDescription());
        response.setAssessedFine(ticket.getAssessedFine());
        response.setStatus(ticket.getStatus());
        response.setIssuedAt(ticket.getIssuedAt());

        return response;
    }

    @Override
    public UpdateTicketResponseDto updateTicket(UpdateTicketRequestDto request, String id) {
        Ticket ticket = repository.findById(id).orElse(null);

        if (ticket == null) {
            return null;
        }

        ticket.setTicketNumber(request.getTicketNumber());
        ticket.setVehicleId(request.getVehicleId());
        ticket.setOffenceId(request.getOffenceId());
        ticket.setOfficerId(request.getOfficerId());
        ticket.setIncidentDateTime(request.getIncidentDateTime());
        ticket.setLocation(request.getLocation());
        ticket.setDescription(request.getDescription());
        ticket.setAssessedFine(request.getAssessedFine());
        ticket.setStatus(request.getStatus());
        ticket.setIssuedAt(request.getIssuedAt());

        repository.save(ticket);

        UpdateTicketResponseDto response = new UpdateTicketResponseDto();
        response.setId(ticket.getId());
        response.setTicketNumber(ticket.getTicketNumber());
        response.setVehicleId(ticket.getVehicleId());
        response.setOffenceId(ticket.getOffenceId());
        response.setOfficerId(ticket.getOfficerId());
        response.setIncidentDateTime(ticket.getIncidentDateTime());
        response.setLocation(ticket.getLocation());
        response.setDescription(ticket.getDescription());
        response.setAssessedFine(ticket.getAssessedFine());
        response.setStatus(ticket.getStatus());
        response.setIssuedAt(ticket.getIssuedAt());

        return response;
    }

    @Override
    public TicketResponseDto viewTicket(String id) {
        Ticket ticket = repository.findById(id).orElse(null);

        if (ticket == null) {
            return null;
        }

        TicketResponseDto response = new TicketResponseDto();
        response.setId(ticket.getId());
        response.setTicketNumber(ticket.getTicketNumber());
        response.setVehicleId(ticket.getVehicleId());
        response.setOffenceId(ticket.getOffenceId());
        response.setOfficerId(ticket.getOfficerId());
        response.setIncidentDateTime(ticket.getIncidentDateTime());
        response.setLocation(ticket.getLocation());
        response.setDescription(ticket.getDescription());
        response.setAssessedFine(ticket.getAssessedFine());
        response.setStatus(ticket.getStatus());
        response.setIssuedAt(ticket.getIssuedAt());

        return response;
    }
}
