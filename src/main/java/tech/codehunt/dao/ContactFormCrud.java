package tech.codehunt.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.codehunt.model.ContactForm;

import java.util.List;

@Repository
public interface ContactFormCrud extends JpaRepository<ContactForm, Integer> {
    @Override
   public  <S extends ContactForm> S save(S entity);

    @Override
   public List<ContactForm> findAll();

    @Override
    void deleteById(Integer id);
}
