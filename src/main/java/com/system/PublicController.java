// Create a new file: PublicController.java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class PublicController {

    @Autowired
    private ChallanService challanService;

    // Show the search page
    @GetMapping("/search")
    public String showSearchPage() {
        return "public/search_challan";
    }

    // Handle the search and show results
    @PostMapping("/view-challan")
    public String viewChallan(@RequestParam("vehicleNumber") String vehicleNumber, Model model) {
        List<Challan> challans = challanService.getChallansByVehicleNumber(vehicleNumber);
        model.addAttribute("challans", challans);
        model.addAttribute("vehicleNumber", vehicleNumber);
        return "public/view_challan";
    }

    // Handle the mock payment
    @PostMapping("/pay-challan/{id}")
    public String payChallan(@PathVariable("id") Long id, Model model) {
        challanService.updatePaymentStatus(id);
        model.addAttribute("challanId", id);
        return "public/payment_success";
    }
}