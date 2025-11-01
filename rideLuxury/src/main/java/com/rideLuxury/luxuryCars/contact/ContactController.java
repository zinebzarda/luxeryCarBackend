package com.rideLuxury.luxuryCars.contact;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ContactController {

    private final ContactService contactService;

    @PostMapping("/send")
    public String sendContact(@RequestBody ContactDTO contactDTO) {
        try {
            // 1️⃣ Traiter la logique de sauvegarde + envoi
            contactService.processContact(contactDTO);

            // 2️⃣ Construire le même message de confirmation pour la réponse
            String confirmationMessage = "Dear " + contactDTO.getName() + ",\n\n" +
                    "Thank you for contacting RideLuxury.\n" +
                    "We have received your message and will get back to you shortly.\n\n" +
                    "Best regards,\nRideLuxury Team";

            return confirmationMessage;

        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Failed to send email: " + e.getMessage();
        }
    }
}
