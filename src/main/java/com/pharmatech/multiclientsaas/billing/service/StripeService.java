//package com.pharmatech.multiclientsaas.billing.service;
//
//import com.stripe.exception.StripeException;
//import com.stripe.model.CheckoutSession;
//import com.stripe.model.Customer;
//import com.stripe.model.Subscription;
//import com.stripe.param.CheckoutSessionCreateParams;
//import com.stripe.param.CustomerCreateParams;
//import com.stripe.param.SubscriptionCreateParams;
//import org.springframework.stereotype.Service;
//
//@Service
//public class StripeService {
//
//    public Customer createCustomer(String email, String tenantId) throws StripeException {
//        CustomerCreateParams params = CustomerCreateParams.builder()
//                .setEmail(email)
//                .putMetadata("tenantId", tenantId)
//                .build();
//        return Customer.create(params);
//    }
//
//    public CheckoutSession createCheckoutSession(String priceId, String customerId, String successUrl, String cancelUrl) throws StripeException {
//        CheckoutSessionCreateParams params =
//                CheckoutSessionCreateParams.builder()
//                        .setMode(CheckoutSessionCreateParams.Mode.SUBSCRIPTION)
//                        .setCustomer(customerId)
//                        .addLineItem(
//                                CheckoutSessionCreateParams.LineItem.builder()
//                                        .setPrice(priceId)
//                                        .setQuantity(1L)
//                                        .build()
//                        )
//                        .setSuccessUrl(successUrl)
//                        .setCancelUrl(cancelUrl)
//                        .build();
//        return CheckoutSession.create(params);
//    }
//
//    public Subscription createSubscription(String customerId, String priceId) throws StripeException {
//        SubscriptionCreateParams params =
//                SubscriptionCreateParams.builder()
//                        .setCustomer(customerId)
//                        .addItem(
//                                SubscriptionCreateParams.Item.builder().setPrice(priceId).build()
//                        )
//                        .build();
//        return Subscription.create(params);
//    }
//}
