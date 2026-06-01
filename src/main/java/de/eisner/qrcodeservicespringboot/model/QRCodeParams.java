package de.eisner.qrcodeservicespringboot.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Range;

/**
 * Represents the parameters required to generate a QR code.
 *
 * @param size       the dimension of the square image (between 150 and 350, defaults to 250)
 * @param type       the image format (png, jpeg, or gif, defaults to png)
 * @param contents   the string data to be encoded in the QR code (cannot be blank)
 * @param correction the error correction level (L, M, Q, H, defaults to L)
 */
public record QRCodeParams(
        @Range(min = 150, max = 350, message = "Image size must be between 150 and 350 pixels")
        Integer size,
        @Pattern(regexp = "(?i)(png|jpeg|gif)$", message = "Only png, jpeg and gif image types are supported")
        String type,
        @NotBlank(message = "Contents cannot be null or blank")
        String contents,
        @Pattern(regexp = "(?i)[LMQH]", message = "Permitted error correction levels are L, M, Q, H")
        String correction
) {

    /**
     * Compact constructor to apply default values for optional parameters.
     */
    public QRCodeParams {
        if (size == null) size = 250;
        if (type == null) type = "png";
        if (correction == null) correction = "L";
    }
}
