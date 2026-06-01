package de.eisner.qrcodeservicespringboot.controller;

import de.eisner.qrcodeservicespringboot.model.QRCodeParams;
import de.eisner.qrcodeservicespringboot.service.QRCodeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for generating QR codes.
 * Exposes the endpoint to request QR code images based on specific parameters.
 */
@RestController
@RequestMapping("/api/qrcode")
public class QRCodeController {

    private final QRCodeService qrCodeService;

    /**
     * Constructs a new QRCodeController with the required service.
     *
     * @param qrCodeService the service used to generate the QR code images
     */
    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    /**
     * Generates a QR code image based on the provided parameters.
     *
     * @param qrcode validated QR code parameters including contents, size, type, and correction level
     * @return a {@link ResponseEntity} containing the generated image
     */
    @GetMapping
    public ResponseEntity<?> getQRCode(@Valid QRCodeParams qrcode) {
        return qrCodeService.createImage(qrcode);
    }
}
