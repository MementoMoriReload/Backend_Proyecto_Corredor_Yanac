package com.example.panalsuite.controller;

import com.example.panalsuite.DTO.*;
import com.example.panalsuite.Service.TicketService;
import com.example.panalsuite.model.Ticket;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.xml.stream.events.Comment;
import java.util.List;

@RestController
@Tag(name = "Tickets", description = "Registro y manipulación de tickets")
@RequestMapping("/api/v1/ticket")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {

        this.service = service;
    }

    @Operation(summary = "Listar Tickets")
    @GetMapping
    public List<TicketResponseDTO> getAllTickets() {

        return service.getAllTickets();
    }

    @Operation(summary = "Obtener el ticket por el ID")
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> getTicketById(@PathVariable Long id) {
        TicketResponseDTO ticket = service.getTicketById(id);
        return ResponseEntity.ok(ticket);
    }

    @Operation(summary = "Registrar un Ticket ID")
    @PostMapping
    public ResponseEntity<TicketResponseDTO> saveTicket(@Valid @RequestBody TicketRequestDTO dto) {
        TicketResponseDTO created = service.saveTicket(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Registrar un comentario debajo de un Ticket ID")
    @PostMapping("{id}/comments")
    public ResponseEntity<TicketResponseDTO> addComment(@PathVariable Long id, @Valid @RequestBody CommentRequestDTO dto) {
        TicketResponseDTO updated = service.addComment(id, dto);
        return ResponseEntity.ok(updated);

    }

    @Operation(summary = "Actualizar el estado de un Ticket ID")
    @PatchMapping("{id}/status")
    public TicketResponseDTO updateStatus(@PathVariable long id, @Valid @RequestBody StatusUpdateDTO dto){
        return service.updateStatus(id, dto.getStatus());
    }   

    @Operation(summary = "Asignar un resolutor a un Ticket ID")
    @PatchMapping("{id}/assign")
    public TicketResponseDTO assign(@PathVariable long id, @RequestBody AssignRequestDTO dto){
        return service.assign(id, dto.getAssignedId());

    }

    @Operation(summary = "Eliminar un ticket ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        service.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

}
