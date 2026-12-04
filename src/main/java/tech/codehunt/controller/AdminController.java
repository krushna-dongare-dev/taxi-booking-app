package tech.codehunt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tech.codehunt.model.ContactForm;
import tech.codehunt.model.ServiceForm;
import tech.codehunt.service.AdminCredentialsService;
import tech.codehunt.service.BookingFormService;
import tech.codehunt.service.ContactFormService;
import tech.codehunt.service.ServiceFormService;

import java.util.List;

@Controller
@RequestMapping("admin")
public class AdminController {
    private ContactFormService contactFormService;
    private AdminCredentialsService adminCredentialsService;
    private BookingFormService bookingFormService;
    private ServiceFormService serviceFormService;
@Autowired
    public void setContactFormService(ContactFormService contactFormService) {
        this.contactFormService = contactFormService;
    }
    @Autowired
    public void setAdminCredentialsService(AdminCredentialsService adminCredentialsService) {
        this.adminCredentialsService = adminCredentialsService;
    }
    @Autowired
    public void setBookingFormService(BookingFormService bookingFormService) {
        this.bookingFormService = bookingFormService;
    }
    @Autowired
    public void setServiceFormService(ServiceFormService serviceFormService) {
        this.serviceFormService = serviceFormService;
    }

    @GetMapping("dashboard")
    public String adminDashboard(){

        return "admin/dashboard";
    }
    @GetMapping("/readAllContacts")
    public String readAllContacts(Model model){
      model.addAttribute("allcontacts",contactFormService.readAllContactsService());
        return "admin/readallcontacts";
    }
    @GetMapping("/deleteContact/{id}")
    public String deleteContactsById(@PathVariable int id, RedirectAttributes redirectAttributes){
        contactFormService.deleteContactservice(id);
        redirectAttributes.addFlashAttribute("message","CONTACT DELETED SUCCESSFULLY");
        return "redirect:/admin/readAllContacts";
    }
    @GetMapping("/changeCredentials")
    public String changeCredentilsView(){

        return "admin/changeCredentials";
    }
    @PostMapping("/changeCredentials")
    public String changeCredentils(
            @RequestParam("oldusername") String oldusername,
            @RequestParam("oldpassword") String oldpassword,
            @RequestParam("newusername") String newusername,
            @RequestParam("newpassword") String newpassword,
            RedirectAttributes redirectAttributes
    ){
        String result = adminCredentialsService.checkAdminCredentials(oldusername, oldpassword);
      //  System.out.println(result);
        if(result.equals("SUCCESS")){
            // PASSWORD UPDATE
            result = adminCredentialsService.updateAdminCredentials(newusername, newpassword, oldusername);
            redirectAttributes.addFlashAttribute("message",result);
        }
        else{
            redirectAttributes.addFlashAttribute("message",result);
        }
        return "redirect:/admin/dashboard";
    }
    @GetMapping("/readAllBookings")
    public String readAllBookings(Model model){
        model.addAttribute("allBookings",bookingFormService.readAllBookingsService());
        return "admin/readallbookings";
    }
    @GetMapping("/deleteBooking/{id}")
    public String deleteBookingById(@PathVariable int id, RedirectAttributes redirectAttributes){
        bookingFormService.deleteBookingService(id);
        redirectAttributes.addFlashAttribute("message","BOOKING DELETED SUCCESSFULLY");
        return "redirect:/admin/readAllBookings"; // Controller ka url fire karenge
    }
    @GetMapping("/addService")
    public String addServiceView(){

        return "admin/addservice"; // Controller ka url fire karenge
    }
    @InitBinder
    public void stopBinding(WebDataBinder webDataBinder){
         webDataBinder.setDisallowedFields("image");
    }
    @PostMapping("/addService")
    public String addService(@ModelAttribute ServiceForm serviceForm, @RequestParam("image") MultipartFile multipartFile,RedirectAttributes redirectAttributes){
        String originalFilename = multipartFile.getOriginalFilename();
        serviceForm.setImage(originalFilename);
        try{
            ServiceForm service = serviceFormService.addService(serviceForm, multipartFile);
            if(service!=null){
                redirectAttributes.addFlashAttribute("msg","Service Added Successfully!");
            }else{
                redirectAttributes.addFlashAttribute("msg","Something Went Wrong!");
            }
        }catch (Exception e){
            redirectAttributes.addFlashAttribute("msg","Something Went Wrong!");

        }
        return "redirect:/admin/addService"; // Controller ka url fire karenge
    }
}
