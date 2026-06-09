package com.learning.courses.repository;

import com.learning.courses.model.Contact;
import com.learning.courses.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepo extends JpaRepository<Contact, Long> {

    List<Contact> findByPerson(Person person);
}
