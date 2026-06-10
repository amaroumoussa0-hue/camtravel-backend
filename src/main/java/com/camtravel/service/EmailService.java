package com.camtravel.service;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.mail.internet.MimeMessage;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage; // 👈 Basit mail için gerekli
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * ✅ ŞİFRE SIFIRLAMA KODU GÖNDERME
     * AuthController içindeki forgotPassword metodunun çalışması için bu şart.
     */
    public void sendSimpleMail(String to, String subject, String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(content);
        mailSender.send(message);
        System.out.println("Bilgilendirme maili gönderildi: " + to);
    }

    /**
     * ✅ PDF BİLET VE REZERVASYON ONAYI GÖNDERME
     * Ödeme tamamlandığında bilet faturası gönderir.
     */
    public void sendBookingConfirmation(String to, String fullName, String tourName, String price) {
        try {
            // 1. MimeMessage Oluşturma (Ek dosya desteği için)
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("CamTravel - Biletiniz Hazır! (" + tourName + ")");

            String mailContent = "Merhaba " + fullName + ",\n\n" +
                    "Ödemeniz başarıyla alındı ve rezervasyonunuz onaylandı.\n" +
                    "Bilet detaylarınız ekteki PDF dosyasında yer almaktadır.\n\n" +
                    "Keyifli yolculuklar dileriz!\n" +
                    "CamTravel Ekibi";
            helper.setText(mailContent);

            // 2. PDF OLUŞTURMA İŞLEMİ
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);

            document.open();
            document.add(new Paragraph("      CAM TRAVEL REZERVASYON FISI"));
            document.add(new Paragraph("=========================================="));
            document.add(new Paragraph("Yolcu Adi: " + fullName));
            document.add(new Paragraph("Satin Alinan Tur: " + tourName));
            document.add(new Paragraph("Odenen Tutar: " + price + " TRY"));
            document.add(new Paragraph("Islem Tarihi: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))));
            document.add(new Paragraph("=========================================="));
            document.add(new Paragraph("\nBu bilet elektronik olarak olusturulmustur."));
            document.close();

            // 3. PDF'i Mail'e Ekleme
            byte[] pdfBytes = outputStream.toByteArray();
            helper.addAttachment("CamTravel_Bilet_" + tourName.replace(" ", "_") + ".pdf",
                    new ByteArrayResource(pdfBytes));

            // 4. Gönder
            mailSender.send(message);
            System.out.println("PDF Bilet başarıyla gönderildi: " + to);

        } catch (Exception e) {
            System.err.println("E-posta gönderim hatası: " + e.getMessage());
            e.printStackTrace();
        }
    }
}