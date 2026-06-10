package com.camtravel.controller;

import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.core.io.FileSystemResource;

import org.springframework.http.ResponseEntity;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.mail.javamail.MimeMessageHelper;

import org.springframework.web.bind.annotation.*;

import java.io.File;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class EmailController {

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/send-ticket")
    public ResponseEntity<?> sendTicket(

            @RequestBody
            Map<String, Object> body
    ) {

        try {

            // =========================
            // REQUEST DATA
            // =========================

            String email =
                    body.get("email")
                            .toString();

            String passenger =
                    body.get("passenger")
                            .toString();

            String title =
                    body.get("title")
                            .toString();

            String seat =
                    body.get("seat")
                            .toString();

            String from =
                    body.get("from")
                            .toString();

            String to =
                    body.get("to")
                            .toString();

            String date =
                    body.get("date")
                            .toString();

            String price =
                    body.get("price")
                            .toString();

            // =========================
            // PDF PATH
            // =========================

            String pdfPath =
                    "ticket.pdf";

            // =========================
            // MIME MESSAGE
            // =========================

            MimeMessage mimeMessage =
                    mailSender
                            .createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            mimeMessage,
                            true
                    );

            helper.setTo(email);

            helper.setSubject(
                    "CamTravel+ Premium Ticket"
            );

            // =========================
            // HTML EMAIL
            // =========================

            String html =

                    "<div style='font-family:Arial;"
                            + "background:#f5f5f5;"
                            + "padding:30px;'>"

                            + "<div style='background:#008751;"
                            + "color:white;"
                            + "padding:25px;"
                            + "border-radius:15px;"
                            + "text-align:center;'>"

                            + "<h1>CAMTRAVEL+</h1>"

                            + "<h2>"
                            + "Cameroon Travel Airlines"
                            + "</h2>"

                            + "<p>"
                            + "The Heartbeat of Africa"
                            + "</p>"

                            + "</div>"

                            + "<div style='background:white;"
                            + "margin-top:20px;"
                            + "padding:25px;"
                            + "border-radius:15px;'>"

                            + "<h2>"
                            + "PREMIUM TRAVEL TICKET"
                            + "</h2>"

                            + "<hr>"

                            + "<p><b>Passenger:</b> "
                            + passenger
                            + "</p>"

                            + "<p><b>Destination:</b> "
                            + title
                            + "</p>"

                            + "<p><b>Route:</b> "
                            + from + " -> " + to
                            + "</p>"

                            + "<p><b>Seat Number:</b> "
                            + seat
                            + "</p>"

                            + "<p><b>Travel Date:</b> "
                            + date
                            + "</p>"

                            + "<p><b>Ticket Price:</b> "
                            + price + " TL"
                            + "</p>"

                            + "<br>"

                            + "<h2 style='color:green;'>"
                            + "CONFIRMED"
                            + "</h2>"

                            + "<br>"

                            + "<p>"
                            + "AFRICA - EUROPE - WORLD"
                            + "</p>"

                            + "<p>"
                            + "Thank you for choosing CamTravel+"
                            + "</p>"

                            + "</div>"

                            + "</div>";

            helper.setText(
                    html,
                    true
            );

            // =========================
            // PDF ATTACHMENT
            // =========================

            File file =
                    new File(pdfPath);

            if (file.exists()) {

                FileSystemResource resource =
                        new FileSystemResource(file);

                helper.addAttachment(
                        "CamTravelTicket.pdf",
                        resource
                );
            }

            // =========================
            // SEND EMAIL
            // =========================

            mailSender.send(
                    mimeMessage
            );

            return ResponseEntity.ok(
                    "EMAIL SENT SUCCESSFULLY"
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .internalServerError()
                    .body(e.getMessage());
        }
    }
}