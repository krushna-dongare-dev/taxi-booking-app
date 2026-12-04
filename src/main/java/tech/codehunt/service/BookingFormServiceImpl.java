package tech.codehunt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.codehunt.dao.BookingFormCrud;
import tech.codehunt.model.BookingForm;

import java.util.List;

@Service
public class BookingFormServiceImpl implements BookingFormService{
    private BookingFormCrud bookingFormCrud;
    @Autowired
    public void setBookingFormCrud(BookingFormCrud bookingFormCrud) {
        this.bookingFormCrud = bookingFormCrud;
    }

    @Override
    public BookingForm saveBookingFormService(BookingForm bookingForm) {
       return  bookingFormCrud.save(bookingForm);

    }

    @Override
    public List<BookingForm> readAllBookingsService() {
       return bookingFormCrud.findAll();

    }

    @Override
    public void deleteBookingService(int id) {
     bookingFormCrud.deleteById(id);
    }
}
