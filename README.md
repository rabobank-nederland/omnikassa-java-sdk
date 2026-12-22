# Rabo Omnikassa Java SDK

This repository contains the official Java SDK for [Rabo OmniKassa](https://www.rabobank.nl/omnikassa).

Rabo Omnikassa offers merchants an all-in-one solution to receive payments on your physical and online locations. It
includes a dashboard that puts you in full control of your Rabo OmniKassa and all products included in it: Rabo
OnlineKassa, payment terminals, Rabo PinBox, Rabo SmartPin, Retourpinnen, Rabo PinTegoed, Rabo Betaalverzoek Plus and
payment brands such as: Maestro, V PAY, iDEAL, MasterCard, Visa, PayPal, Billink and Sofort.

The Java SDK allows Java developers to integrate their web shop with Rabo OmniKassa to handle online payments. Note that
besides using an SDK Rabo OmniKassa also provides other ways to integrate that may require less effort. More information
on this topic can be found on the [Developer Portal](https://developer.rabobank.nl/overview/rabo-omnikassa) of Rabobank.

To download the SDK go the [Releases section](https://github.com/rabobank-nederland/omnikassa-java-sdk/releases).
Download the appropriate release. When opening the ZIP file you can find the SDK jar file as well as additional jar
files that are required.

Detailed developer documentation on how to use the Java SDK as well as contact information can be found in
the [SDK manual](https://github.com/rabobank-nederland/omnikassa-sdk-doc/blob/main/README.md).

## Release notes

### Version 1.19.2

* Added optional refund reason support to SDK refund requests.
* Added optional consumer contact details to SDK refund requests.

### Version 1.19.1

* Added SDK support for sending X-Plugin-Name and X-Plugin-Version headers on order announcement calls.
* Added support for optional plugin metadata in SDK requests via the new ClientMetadata model (pluginName and pluginVersion).
* Added endpoint methods to set and retrieve full client metadata.

### Version 1.19.0

* Removed support for retrieving iDEAL issuers.
* Removed related response models and endpoint methods.
* Updated the SDK to align with the current payment flow where issuer selection happens on the iDEAL payment page.

### Version 1.18.4

* Removed GET iDEAL issuers functionality

### Version 1.18.3

* Resolved an issue with initializing refunds

### Version 1.18.2

* Order status functionality is included in the example integration.
* Landing page after finishing ideal fast checkout order is included in the example integration.

### Version 1.18.1

* Removing omnikassa-sandbox-api suffix for sandbox environment.

### Version 1.18.0

* ⚠️ Manual base URL configuration required.

Updates the SDK to use the new `api.pay.rabobank.nl` domain and now appends the required `omnikassa-api` path internally.
If you set the base URL yourself, ensure it contains only the domain (no path segments). See the examples below for the correct format.

Correct vs. Incorrect Configuration Examples

| Environment | ❌ Incorrect URL                                            | ✅ Correct URL                      |
|-------------|------------------------------------------------------------|-------------------------------------|
| Production  | https://api.pay.rabobank.nl/omnikassa-api/                 | https://api.pay.rabobank.nl/        |
| Sandbox     | https://api.pay-sandbox.rabobank.nl/omnikassa-api-sandbox/ | https://api.pay-sandbox.rabobank.nl/ |

* Extended SDK to support ideal fast checkout.

### Version 1.17.0

* Extended SDK to support cards on file merchant orders.

### Version 1.16.0

* Extended SDK to retrieve status of order for a specific merchant.

### Version 1.15.0

* Removed support and mentions of Payment Brand AFTERPAY.
* Added payment brand BILLINK.
* Expanded the list of possible genders with a new option (O – Other)

### Version 1.14.1

* Added support for nullable fields in RefundDetailsResponse

### Version 1.14.0

* Added support for setting the partnerReference id and user agent in the X-Api-User-Agent header.
* Added new optional shopperBankstatementReference field to order announcement

### Version 1.13.0

* Return payment brand as a string in the transaction status response to enable seamless integration of new payment
  brands without updating the sdk

### Version 1.12.0

* Extended SDK to support refunds.

### Version 1.11.0

* Extended SDK to support Sofort as a payment brand.

### Version 1.10.0

* Extended SDK to retrieve a list of iDEAL issuers.
* Extended SDK to allow the iDEAL issuer to be passed in the order announcement.
* Extended SDK to allow the payment result page (also known as the 'thank-you' page) to be skipped in the payment
  process.
* Extended SDK to allow the name of the customer to be passed in the order announcement.
