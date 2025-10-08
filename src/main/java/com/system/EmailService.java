// Create a new file: EmailService.java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendChallanNotification(Challan challan) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(challan.getViolatorEmail());
        message.setSubject("E-Challan Issued for Vehicle: " + challan.getVehicleNumber());

        String emailBody = "Dear Citizen,\n\n"
                + "An e-challan has been issued against your vehicle.\n\n"
                + "Challan Details:\n"
                + "  - Vehicle Number: " + challan.getVehicleNumber() + "\n"
                + "  - Violation: " + challan.getViolation() + "\n"
                + "  - Fine Amount: $" + challan.getFineAmount() + "\n"
                + "  - Date: " + challan.getDate() + "\n\n"
                + "Please pay the fine at your earliest convenience.\n\n"
                + "Thank you,\n"
                + "Traffic Police Department";

        message.setText(emailBody);

        try {
            mailSender.send(message);
            System.out.println("Email sent successfully to " + challan.getViolatorEmail());
        } catch (Exception e) {
            System.err.println("Error sending email: " + e.getMessage());
        }
    }
}