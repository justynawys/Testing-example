package com.learning.courses.api.rest.controller;

import com.learning.courses.dto.ContactDTO;
import com.learning.courses.dto.CreateContactDTO;
import com.learning.courses.service.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    @Operation(summary = "Create contact")
    public Long createContact(@RequestBody CreateContactDTO createContactDTO) {
        return contactService.createContact(createContactDTO);
    }

    @GetMapping("/person/{personId}")
    public List<ContactDTO> getAllContacts(@PathVariable Long personId) {
        return contactService.getAllContacts(personId);
    }

    @GetMapping("/{id}")
    public ContactDTO getContact(@PathVariable Long id) {
        return contactService.getContact(id);
    }

    @PutMapping("/{id}")
    public ContactDTO updateContact(@PathVariable Long id, @RequestBody ContactDTO contactDTO) {
        return contactService.updateContact(id,contactDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
    }
}
