package de.eisner.qrcodeservicespringboot.exception;

/**
 * Data transfer object representing an error message returned to the client.
 */
public class ErrorResponse {
    private String error;

    /**
     * Creates a new ErrorResponse with a specific message.
     *
     * @param error the error message string
     */
    public ErrorResponse(String error) {
        this.error = error;
    }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}
