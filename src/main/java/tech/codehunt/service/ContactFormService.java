package tech.codehunt.service;

import tech.codehunt.model.ContactForm;

import java.util.List;

public interface ContactFormService {
    public ContactForm saveContactFormService(ContactForm contactForm);
    public List<ContactForm> readAllContactsService();
    public void deleteContactservice(int id);
}
