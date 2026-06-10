package com.camtravel.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class QrCodeService {

    public static String generateQRCode(String bookingId) {

        try {

            QRCodeWriter qrCodeWriter = new QRCodeWriter();

            BitMatrix matrix = qrCodeWriter.encode(
                    bookingId,
                    BarcodeFormat.QR_CODE,
                    250,
                    250
            );

            BufferedImage image = new BufferedImage(
                    250,
                    250,
                    BufferedImage.TYPE_INT_RGB
            );

            for (int x = 0; x < 250; x++) {
                for (int y = 0; y < 250; y++) {

                    image.setRGB(
                            x,
                            y,
                            matrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF
                    );
                }
            }

            String path = "ticket_qr_" + bookingId + ".png";

            ImageIO.write(image, "PNG", new File(path));

            return path;

        } catch (Exception e) {

            throw new RuntimeException(e);

        }
    }
}