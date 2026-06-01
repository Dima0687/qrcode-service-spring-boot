<div align=center>

# QR Code Generator Service
</div>

<p align=center>
  <img src="./qrcode_service.png" style="align: center; width: 300px">
</p>

#

<details>
<summary>German</summary>

###

Dieses Projekt ist ein spezialisierter REST-Microservice zur dynamischen Generierung von QR-Codes, entwickelt mit Spring Boot 4. Es ermöglicht Clients, personalisierte QR-Codes mit variabler Größe, Fehlerkorrektur und verschiedenen Bildformaten über eine einfache API abzurufen. Der Fokus lag auf der Integration der ZXing-Bibliothek und einer präzisen Validierung von Request-Parametern.

<div align=center>

# Features & Highlights
</div>

* ***ZXing Integration:*** Hochperformante Generierung von QR-Codes durch die Einbindung der `Google ZXing Core- und JavaSE-Bibliotheken`.
* ***Priorisiertes Error-Handling:*** Ein globaler `ExceptionHandler`, der Validierungsfehler nach einer strikten Priorität filtert (`Contents > Size > Correction > Type`), um exakt die Anforderungen automatisierter Testumgebungen zu erfüllen.
* ***Automatisierte Bildkonvertierung:*** Konfiguration eines `BufferedImageHttpMessageConverter`, der es ermöglicht, `java.awt.image.BufferedImage` direkt als binären Datenstrom im HTTP-Response-Body zurückzugeben.
* ***Flexible Parameter:*** Unterstützung für dynamische Bildgrößen (`150-350px`), verschiedene Bildformate (`PNG, JPEG, GIF`) und alle vier QR-Fehlerkorrektur-Level (`L (7% dmg), M (15% dmg), Q (25% dmg), H (30% dmg)`).
* ***Standardisierte API-Antworten:*** Konsistente Fehlerberichterstattung im JSON-Format bei ungültigen Eingaben.

<div align=center>

# API Nutzung
</div>

***Die API bietet zwei Haupt-Endpunkte zur Interaktion:***

1. **Health Check: * GET /api/health**

    * Gibt 200 OK zurück, um die Verfügbarkeit des Dienstes zu bestätigen.

1. **QR-Code Generierung:**

    * **GET** `/api/qrcode?contents={text}&size={int}&type={format}&correction={level}`

    * **Parameter:**
      * `contents:` Der zu kodierende Text (Pflichtfeld).
      * `size:` Bildgröße in Pixeln (`150-350, Standard: 250`).
      * `type:` Bildformat (`png, jpeg, gif, Standard: png`).
      * `correction:` Fehlerkorrektur-Level (`L (7% dmg), M (15% dmg), Q (25% dmg), H (30% dmg) Standard: L`).
1. **Beispiel-Request:**
    * **GET** `/api/qrcode?contents=HelloSpring&size=300&type=png&correction=H`

<div align=center>

# Installation
</div>


* ***Repository klonen:***
`git clone git@github.com:Dima0687/qrcode-service-spring-boot.git`

* ***Abhängigkeiten:*** Das Projekt nutzt Maven/Gradle mit den ZXing-Dependencies.

* ***Anwendung starten:*** Starte die Anwendung über die `QrcodeServiceSpringBootApplication.java`. Der Server läuft standardmäßig auf Port 8181.

<div align=center>

# Fazit
</div>


Die Entwicklung dieses Services vertiefte mein Verständnis für das Handling binärer Datenströme in REST-Schnittstellen. Besonders lehrreich war die Implementierung der `BufferedImage`-Konverter, da dies die manuelle Konvertierung in Byte-Arrays im Controller überflüssig macht. Zudem bot die strikte Priorisierung der Validierungsmeldungen im `GlobalExceptionHandler` eine spannende Herausforderung im Bereich des API-Designs und der Fehlerkommunikation.

</details>

<details open>
<summary>English</summary>

This project is a specialized REST microservice for the dynamic generation of QR codes, developed with **Spring Boot 4**. It allows clients to retrieve personalized QR codes with variable sizes, error correction levels, and various image formats via a simple API. The focus was on integrating the **ZXing library** and implementing precise request parameter validation.

<div align=center>

# Features & Highlights
</div>

* ***ZXing Integration:*** High-performance QR code generation by integrating the `Google ZXing Core and JavaSE libraries`.
* ***Prioritized Error Handling:*** A global `ExceptionHandler` that filters validation errors according to a strict priority (`Contents > Size > Correction > Type`) to meet the exact requirements of automated testing environments.
* ***Automated Image Conversion:*** Configuration of a `BufferedImageHttpMessageConverter`, which allows `java.awt.image.BufferedImage` to be returned directly as a binary data stream in the HTTP response body.
* ***Flexible Parameters:*** Support for dynamic image sizes (`150-350px`), various image formats (`PNG, JPEG, GIF`), and all four QR error correction levels (`L (7% dmg), M (15% dmg), Q (25% dmg), H (30% dmg)`).
* ***Standardized API Responses:*** Consistent error reporting in JSON format for invalid inputs.

<div align=center>

# API Usage
</div>

***The API provides two main endpoints for interaction:***

1. **Health Check: * GET /api/health**

    * Returns `200 OK` to verify the availability of the service.

1. **QR Code Generation:**

    * **GET** `/api/qrcode?contents={text}&size={int}&type={format}&correction={level}`

    * **Parameters:**
      * `contents:` The text to be encoded (Mandatory).
      * `size:` Image size in pixels (`150-350, Default: 250`).
      * `type:` Image format (`png, jpeg, gif, Default: png`).
      * `correction:` Error correction level (`L (7% dmg), M (15% dmg), Q (25% dmg), H (30% dmg), Default: L`).
1. **Example Request:**
    * **GET** `/api/qrcode?contents=HelloSpring&size=300&type=png&correction=H`

<div align=center>

# Installation
</div>


* ***Clone the Repository:***
`git clone git@github.com:Dima0687/qrcode-service-spring-boot.git`

* ***Dependencies:*** The project uses Maven/Gradle with ZXing dependencies.

* ***Start the Application:*** Run the application via `QrcodeServiceSpringBootApplication.java`. The server runs on port 8181 by default.

<div align=center>

# Conclusion
</div>


Developing this service deepened my understanding of handling binary data streams within REST interfaces. Integrating the `BufferedImage` converter was particularly insightful, as it removes the need for manual byte-array conversion inside the controller. Furthermore, the strict prioritization of validation messages in the `GlobalExceptionHandler` presented an exciting challenge in API design and error communication.

</details>