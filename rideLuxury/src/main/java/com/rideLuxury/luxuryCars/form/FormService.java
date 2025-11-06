package com.rideLuxury.luxuryCars.form;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import com.rideLuxury.luxuryCars.car.Car;
import com.rideLuxury.luxuryCars.car.CarRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FormService {

    private final FormRepository repository;
    private final FormMapper mapper;
    private final CarRepository carRepository;

    @Autowired
    private JavaMailSender mailSender;

    // ✅ Crée le formulaire avec la voiture
    public FormDTO createFormWithCar(Long carId, FormDTO dto) throws IOException {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + carId));

        dto.setCarModel(car.getName());

        Form saved = repository.save(mapper.toEntity(dto));

        try {
            byte[] pdfBytes = generatePdf(saved);
            sendAdminEmailWithPdf(saved, pdfBytes);
            sendClientConfirmationEmail(saved);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return mapper.toDto(saved);
    }

    public List<FormDTO> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    // === Génération PDF doré/noir avec logo ===
    private byte[] generatePdf(Form form) throws DocumentException, IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);
        PdfWriter writer = PdfWriter.getInstance(document, out);

        document.open();

        // === Fonts ===
        Font titleFont = new Font(Font.HELVETICA, 22, Font.BOLD, new Color(203, 168, 89)); // doré
        Font subtitleFont = new Font(Font.HELVETICA, 16, Font.BOLD, new Color(212, 175, 55));
        Font textFont = new Font(Font.HELVETICA, 12, Font.NORMAL, Color.WHITE);

        // === Background noir ===
        PdfContentByte canvas = writer.getDirectContentUnder();
        Rectangle rect = new Rectangle(document.getPageSize());
        rect.setBackgroundColor(new Color(34, 34, 34));
        canvas.rectangle(rect);

        // === Logo ===
        try {
            Image logo = Image.getInstance(getClass().getResource("/static/logo.png")); // chemin logo
            logo.scaleToFit(120, 60);
            logo.setAlignment(Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception e) {
            // ignore si logo absent
        }

        document.add(new Paragraph("\n"));
        document.add(new Paragraph("Luxury SuperCar Booking Request", titleFont));
        document.add(new Paragraph("\n"));

        // === Car Info ===
        document.add(new Paragraph("Car Information", subtitleFont));
        document.add(new Paragraph("Model: " + form.getCarModel(), textFont));
        document.add(new Paragraph("Color: " + form.getCarColor(), textFont));
        document.add(new Paragraph("Start Date: " + form.getStartDate().format(DateTimeFormatter.ISO_DATE), textFont));
        document.add(new Paragraph("End Date: " + form.getEndDate().format(DateTimeFormatter.ISO_DATE), textFont));
        document.add(new Paragraph("\n"));

        // === Client Info ===
        document.add(new Paragraph("Client Information", subtitleFont));
        document.add(new Paragraph("Name: " + form.getName(), textFont));
        document.add(new Paragraph("Country: " + form.getCountry(), textFont));
        document.add(new Paragraph("Phone: " + form.getPhone(), textFont));
        document.add(new Paragraph("Email: " + form.getEmail(), textFont));
        document.add(new Paragraph("\n"));

        // === Message ===
        document.add(new Paragraph("Additional Requests / Message", subtitleFont));
        document.add(new Paragraph(form.getMessage(), textFont));

        document.close();
        return out.toByteArray();
    }

    // === Envoi email admin avec PDF attaché ===
    private void sendAdminEmailWithPdf(Form form, byte[] pdfBytes) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo("zinebzarda1@gmail.com"); // ton email admin
        helper.setSubject("🆕 New Booking Request - " + form.getName());
        helper.setText("A new booking has been made for car model: " + form.getCarModel() + ".\n\nSee attached PDF.");
        helper.addAttachment("Booking-" + form.getId() + ".pdf", new ByteArrayResource(pdfBytes));

        mailSender.send(message);
    }

    // === Envoi email confirmation au client ===
    private void sendClientConfirmationEmail(Form form) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        helper.setTo(form.getEmail());
        helper.setSubject("✅ Ride Luxury - Booking Confirmation");
        helper.setText("Dear " + form.getName() + ",\n\n" +
                "Your booking request for the car model " + form.getCarModel() + " has been successfully received.\n" +
                "We will contact you shortly to confirm the details.\n\n" +
                "Best regards,\nRide Luxury Team");

        mailSender.send(message);
    }
}
