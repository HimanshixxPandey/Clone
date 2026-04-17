package com.springboot.project.clone.Services;

import com.springboot.project.clone.Dto.Subscriptiom.CheckoutRequest;
import com.springboot.project.clone.Dto.Subscriptiom.CheckoutResponse;
import com.springboot.project.clone.Dto.Subscriptiom.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {
    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest checkoutRequest);

    PortalResponse openCustomerPortal(Long userId);
    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
