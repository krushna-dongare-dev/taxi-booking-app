package tech.codehunt.service;

import tech.codehunt.model.BookingForm;
import tech.codehunt.model.ContactForm;

import java.util.List;

public interface BookingFormService {
    public BookingForm saveBookingFormService(BookingForm bookingForm);
    public List<BookingForm> readAllBookingsService();
    public void deleteBookingService(int id);
}
