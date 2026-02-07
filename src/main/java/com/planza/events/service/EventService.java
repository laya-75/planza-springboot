package com.planza.events.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.planza.events.DTO.EventDTO;
import com.planza.events.repository.EventRepo;

@Service
public class EventService {
    
    @Autowired
    private EventRepo eventRepo;
    
    public List<EventDTO> getAllEvents() {
        return eventRepo.findAll();
    }
    
    public Optional<EventDTO> getEventById(Long id) {
        return eventRepo.findById(id);
    }
    
    public EventDTO createEvent(EventDTO event) {
        return eventRepo.save(event);
    }
    
    public EventDTO updateEvent(Long id, EventDTO eventDetails) {
        Optional<EventDTO> optionalEvent = eventRepo.findById(id);
        if (optionalEvent.isPresent()) {
            EventDTO event = optionalEvent.get();
            event.setTitle(eventDetails.getTitle());
            event.setDate(eventDetails.getDate());
            event.setLocation(eventDetails.getLocation());
            event.setDescription(eventDetails.getDescription());
            event.setStatus(eventDetails.getStatus());
            return eventRepo.save(event);
        }
        return null;
    }
    
    public boolean deleteEvent(Long id) {
        if (eventRepo.existsById(id)) {
            eventRepo.deleteById(id);
            return true;
        }
        return false;
    }
}