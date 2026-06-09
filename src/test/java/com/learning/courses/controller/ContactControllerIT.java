package com.learning.courses.controller;

import com.learning.courses.AbstractIntegrationTest;
import com.learning.courses.dto.CreateContactDTO;
import com.learning.courses.model.Contact;
import com.learning.courses.model.Person;
import com.learning.courses.repository.ContactRepo;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.HttpClients;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;

public class ContactControllerIT extends AbstractIntegrationTest {

    private static final Long STUDENT_ID = 10L;

    @Autowired
    private ContactRepo contactRepo;

    @Test
    @Sql("/sql/createContactInit.sql")
    void createContact() throws Exception {
        //given
        final HttpPost httpPost = new HttpPost("/api/contacts");
        CreateContactDTO contactDTO = CreateContactDTO.builder()
                .email("email")
                .address("Siedlce, Starowiejska 5")
                .phoneNumber("4562341876")
                .personId(STUDENT_ID)
                .build();

        initRequestWithBody(contactDTO, httpPost);

        //when
        try (var client = HttpClients.createDefault()) {
            var response = client.execute(getHttpHost(), httpPost);

            var contactId = retrieveResourceFromResponse(response, Long.class);

            //then
            var contactOpt = contactRepo.findById(contactId);

            assertThat(response.getStatusLine().getStatusCode()).isEqualTo(HttpStatus.OK.value());
            assertThat(contactOpt).isPresent()
                    .map(Contact::getPerson)
                    .map(Person::getId).get()
                    .isEqualTo(STUDENT_ID);
        }
    }

    @Test
    @Sql("/sql/createContactInit.sql")
    void createContactShouldThrowExceptionWhenPersonRoleIsNotStudent() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void createContactShouldThrowExceptionWhenPersonNotFound() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void getAllContactsSuccessful() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void getAllContactsShouldThrowExceptionWhenPersonNotFound() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void getContactSuccessful() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void getContactShouldThrowExceptionWhenContactNotFound() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void updateContactSuccessful() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void updateContactShouldThrowExceptionWhenContactNotFound() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void deleteContactSuccessful() {}

    @Test
    @Sql("/sql/createContactInit.sql")
    void deleteContactShouldThrowExceptionWhenContactNotFound() {}
}
