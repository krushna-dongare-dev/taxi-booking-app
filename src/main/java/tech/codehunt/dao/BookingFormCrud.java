package tech.codehunt.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.codehunt.model.BookingForm;
import tech.codehunt.model.ContactForm;

import java.util.List;

@Repository
public interface BookingFormCrud extends JpaRepository<BookingForm, Integer> {
    @Override
   public  <S extends BookingForm> S save(S entity);
    @Override
    public List<BookingForm> findAll();

    @Override
    void deleteById(Integer id);
}
