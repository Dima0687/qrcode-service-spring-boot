package de.eisner.qrcodeservicespringboot.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import de.eisner.qrcodeservicespringboot.model.QRCodeParams;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.awt.image.BufferedImage;
import java.util.Map;

/**
 * Service responsible for the logic of creating QR code images using the ZXing library.
 */
@Service
public class QRCodeService {

    /**
     * Generates a QR code image as a {@link BufferedImage} and wraps it in a {@link ResponseEntity}.
     * Sets the appropriate Media Type (PNG, JPEG, GIF) based on the request.
     *
     * @param qrcode the parameters for QR code generation
     * @return a response entity containing the image and status headers
     * @throws ResponseStatusException if the encoding process fails
     */
    public ResponseEntity<BufferedImage> createImage(QRCodeParams qrcode) {
        QRCodeWriter writer = new QRCodeWriter();
        Map<EncodeHintType, ?> hints = Map.of(EncodeHintType.ERROR_CORRECTION,
                switch (qrcode.correction().toUpperCase()) {
                    case "M" -> ErrorCorrectionLevel.M;
                    case "Q" -> ErrorCorrectionLevel.Q;
                    case "H" -> ErrorCorrectionLevel.H;
                    default -> ErrorCorrectionLevel.L;
                });

        try {
            BitMatrix bitMatrix = writer.encode(
                    qrcode.contents(), BarcodeFormat.QR_CODE, qrcode.size(), qrcode.size(), hints);
            return ResponseEntity.ok()
                    .contentType(switch (qrcode.type().toLowerCase()) {
                        case "gif" -> MediaType.IMAGE_GIF;
                        case "jpeg" -> MediaType.IMAGE_JPEG;
                        default -> MediaType.IMAGE_PNG;
                    })
                    .body(MatrixToImageWriter.toBufferedImage(bitMatrix));
        } catch (WriterException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Couldn't create the qr code");
        }
    }

}
