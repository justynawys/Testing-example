package com.learning.courses.service;

import com.learning.courses.dto.ContactDTO;
import com.learning.courses.dto.CreateContactDTO;
import com.learning.courses.exception.EntityNotFoundException;
import com.learning.courses.exception.InvalidRoleException;
import com.learning.courses.mapper.ContactMapper;
import com.learning.courses.model.Contact;
import com.learning.courses.model.Person;
import com.learning.courses.model.enums.Role;
import com.learning.courses.repository.ContactRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepo contactRepo;
    private final ContactMapper contactMapper;
    private final PersonService personService;

    @Transactional
    public Long createContact(CreateContactDTO createContactDTO) {
        final Contact contact = contactMapper.toEntity(createContactDTO);
        Person person = personService.getPersonEntity(contact.getPerson().getId());
        if (person.getRole() != Role.STUDENT) {
            throw new InvalidRoleException(person.getId(), Role.STUDENT, person.getRole());
        }
        return contactRepo.save(contact).getId();
    }

    @Transactional(readOnly = true)
    public List<ContactDTO> getAllContacts(Long personId) {
        Person person = personService.getPersonEntity(personId);
        return contactRepo.findByPerson(person).stream()
                .map(contactMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ContactDTO getContact(Long id) {
        return contactRepo.findById(id)
                .map(contactMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException(id, Contact.class.getSimpleName()));
    }

    public ContactDTO updateContact(Long id, ContactDTO contactDTO) {
        Contact contact = contactRepo.findById(id).orElseThrow(() -> new EntityNotFoundException(id, Contact.class.getSimpleName()));
        if (contactDTO.getAddress() != null) {
            contact.setAddress(contactDTO.getAddress());
        }
        if (contactDTO.getPhoneNumber() != null) {
            contact.setPhoneNumber(contactDTO.getPhoneNumber());
        }
        contactRepo.save(contact);
        return contactMapper.toDTO(contact);
    }

    public void deleteContact(Long id) {
        contactRepo.deleteById(id);
    }
}
