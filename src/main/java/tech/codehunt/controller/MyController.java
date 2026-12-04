package tech.codehunt.controller;


import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tech.codehunt.model.BookingForm;
import tech.codehunt.model.ContactForm;
import tech.codehunt.model.ServiceForm;
import tech.codehunt.service.BookingFormService;
import tech.codehunt.service.ContactFormService;
import tech.codehunt.service.ContactFormServiceImpl;
import tech.codehunt.service.ServiceFormService;

import java.util.List;

@Controller
public class MyController {

    private ContactFormService contactFormService;
    private BookingFormService bookingFormService;
    private ServiceFormService serviceFormService;
    @Autowired
    public void setBookingFormService(BookingFormService bookingFormService) {
        this.bookingFormService = bookingFormService;
    }
    @Autowired
    public void setContactFormService(ContactFormService contactFormService) {
        this.contactFormService = contactFormService;
    }

    @Autowired
    public void setServiceFormService(ServiceFormService serviceFormService) {
        this.serviceFormService = serviceFormService;
    }

    @GetMapping(path={"/","home","welcome","index"})
    public String welcomeView(HttpServletRequest req, Model model){
        String requestURI = req.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        model.addAttribute("bookingForm",new BookingForm());
        return "index";
    }
    @GetMapping("about")
    public String aboutView(HttpServletRequest req, Model model){
        String requestURI = req.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        return "about";
    }

    @GetMapping("cars")
    public String carsView(HttpServletRequest req, Model model){
        String requestURI = req.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        return "cars";
    }
    @GetMapping("services")
    public String servicesView(HttpServletRequest req, Model model){
        String requestURI = req.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);

        // Data Collection
        List<ServiceForm> allServices =serviceFormService.readAllServices();
        model.addAttribute("allservices",allServices);
        return "services";
    }
    @GetMapping("contacts")
    public String contactsView(HttpServletRequest req, Model model){
        String requestURI = req.getRequestURI();
        model.addAttribute("myCurrentPage",requestURI);
        model.addAttribute("contactForm", new ContactForm());
        return "contacts";
    }
    @GetMapping("/login")
    public String adminLoginView(HttpServletRequest request, Model model){
        ServletContext servletContext = request.getServletContext();
        Object attribute = servletContext.getAttribute("logout");
        if(attribute instanceof Boolean){
            model.addAttribute("logout", attribute);
            servletContext.removeAttribute("logout");
        }
        return "adminlogin";
    }
    @PostMapping("contactform")
    public String contactForm(@Valid @ModelAttribute ContactForm contactForm,
                              BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            model.addAttribute("bindingResult", bindingResult);
            return "contacts";
        }
        ContactForm saveContactFormService = contactFormService.saveContactFormService(contactForm);
        if(saveContactFormService!=null){
            redirectAttributes.addFlashAttribute("message", "Message sent successfully");
        }
        else {
            redirectAttributes.addFlashAttribute("message", "Something went wrong");
        }
        return "redirect:/contacts";
    }
    @PostMapping("bookingform")
    public String bookingForm(@Valid @ModelAttribute BookingForm bookingForm,
                              BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            model.addAttribute("bindingResult", bindingResult);
            return "index";
        } else if (bookingForm.getAdult() + bookingForm.getChildren()>4) {
            model.addAttribute("message", "The total no of adult and children cannot exceed 4");
            return "index";
        }
        //service
        BookingForm saveBookingFormService = bookingFormService.saveBookingFormService(bookingForm);
        if(saveBookingFormService!=null){
            redirectAttributes.addFlashAttribute("message", "Message sent successfully");
        }
        else {
            redirectAttributes.addFlashAttribute("message", "Something went wrong");
        }
        return "redirect:/index";
    }

}
