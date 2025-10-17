package com.pharmatech.multiclientsaas.controller;

import com.pharmatech.multiclientsaas.util.IdempotencyService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.model.Invoice;
import com.stripe.model.Subscription;
import com.stripe.net.Webhook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stripe/webhook")
public class StripeWebhookController {

    private final String endpointSecret;
    private final IdempotencyService idempotencyService;

    public StripeWebhookController(
            @Value("${stripe.webhook-secret}") String endpointSecret,
            IdempotencyService idempotencyService) {
        this.endpointSecret = endpointSecret;
        this.idempotencyService = idempotencyService;
    }

    @PostMapping
    public ResponseEntity<String> handle(@RequestBody String payload,
                                         @RequestHeader("Stripe-Signature") String sigHeader) {
        Event event;
        try {
            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);
        } catch (SignatureVerificationException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid signature");
        }

        if (idempotencyService.isProcessed(event.getId())) {
            return ResponseEntity.ok("Already processed");
        }

        switch (event.getType()) {
            case "invoice.payment_succeeded":
                Invoice invoice = (Invoice) event.getDataObjectDeserializer().getObject().orElse(null);
                if (invoice != null) {
                    // TODO: mark invoice as PAID in your DB
                }
                break;
            case "customer.subscription.created":
            case "customer.subscription.updated":
                Subscription subscription = (Subscription) event.getDataObjectDeserializer().getObject().orElse(null);
                if (subscription != null) {
                    // TODO: update subscription in your DB
                }
                break;
            case "invoice.payment_failed":
                // TODO: mark invoice as FAILED
                break;
            default:
                // Ignore other events
                break;
        }

        idempotencyService.markProcessed(event.getId());
        return ResponseEntity.ok("Success");
    }
}
