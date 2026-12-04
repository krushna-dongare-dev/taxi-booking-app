package tech.codehunt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.codehunt.dao.ContactFormCrud;
import tech.codehunt.model.ContactForm;

import java.util.List;

@Service
public class ContactFormServiceImpl implements ContactFormService{
    private ContactFormCrud contactFormCrud;

    @Autowired
    public void setContactFormCrud(ContactFormCrud contactFormCrud) {
        this.contactFormCrud = contactFormCrud;
    }

    @Override
    public ContactForm saveContactFormService(ContactForm contactForm) {
          return contactFormCrud.save(contactForm);
    }

    @Override
    public List<ContactForm> readAllContactsService() {
       return contactFormCrud.findAll();
    }

    @Override
    public void deleteContactservice(int id) {
        contactFormCrud.deleteById(id);
    }
}
