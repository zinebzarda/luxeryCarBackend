package com.rideLuxury.luxuryCars.contact;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactService {

    private final JavaMailSender mailSender;
    private final ContactRepository contactRepository;
    private final ContactMapper contactMapper;

    @Value("${rideLuxury.admin.email:zinebzarda1@gmail.com}")
    private String adminEmail;

    @Value("${rideLuxury.name:MonLuxuryCar}")
    private String luxuryName;

    public void processContact(ContactDTO dto) {
        Contact contact = contactMapper.toEntity(dto);
        contactRepository.save(contact);
        sendContactEmails(contact);
    }

    private void sendContactEmails(Contact contact) {
        try {
            // 1️⃣ Email à l’administrateur
            SimpleMailMessage adminMsg = new SimpleMailMessage();
            adminMsg.setTo(adminEmail);
            adminMsg.setSubject("New Contact Message - " + contact.getName());
            adminMsg.setText(buildAdminMessage(contact));
            mailSender.send(adminMsg);

            // 2️⃣ Email de confirmation au client
            SimpleMailMessage customerMsg = new SimpleMailMessage();
            customerMsg.setTo(contact.getEmail());
            customerMsg.setSubject("Thank you for contacting " + luxuryName);
            customerMsg.setText(buildCustomerMessage(contact));
            mailSender.send(customerMsg);

        } catch (Exception e) {
            System.err.println("❌ Email sending failed: " + e.getMessage());
        }
    }

    private String buildAdminMessage(Contact contact) {
        return "📩 New Contact Message:\n\n" +
                "Name: " + contact.getName() + "\n" +
                "Email: " + contact.getEmail() + "\n" +
                "Phone: " + contact.getPhone() + "\n" +
                "Subject: " + contact.getSubject() + "\n\n" +
                "Message:\n" + contact.getMessage() + "\n\n" +
                "Sent on: " + contact.getDateSent();
    }

    private String buildCustomerMessage(Contact contact) {
        return "Dear " + contact.getName() + ",\n\n" +
                "Thank you for contacting " + luxuryName + ".\n" +
                "We’ve received your message and will respond shortly.\n\n" +
                "Best regards,\n" +
                luxuryName + " Team";
    }
}
