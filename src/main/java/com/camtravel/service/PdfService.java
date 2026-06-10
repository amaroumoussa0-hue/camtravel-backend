package com.camtravel.service;

import com.camtravel.entity.Booking;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageDataFactory;

public class PdfService {

    public static String generateTicket(Booking booking, String qrPath) {

        try {

            String fileName = "ticket_" + booking.getId() + ".pdf";

            PdfWriter writer = new PdfWriter(fileName);

            PdfDocument pdf = new PdfDocument(writer);

            Document document = new Document(pdf);

            document.add(new Paragraph("CAMTRAVEL TOUR TICKET"));
            document.add(new Paragraph("Booking ID: " + booking.getId()));
            document.add(new Paragraph("Tour: " + booking.getTour().getTitle()));
            document.add(new Paragraph("Destination: " + booking.getTour().getDestination()));
            document.add(new Paragraph("Price: " + booking.getTour().getPrice()));

            Image qr = new Image(
                    ImageDataFactory.create(qrPath)
            );

            document.add(qr);

            document.close();

            return fileName;

        } catch (Exception e) {

            throw new RuntimeException(e);

        }
    }
}