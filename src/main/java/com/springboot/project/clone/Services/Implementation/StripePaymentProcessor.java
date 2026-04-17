package com.springboot.project.clone.Services.Implementation;

import com.springboot.project.clone.Dto.Subscriptiom.CheckoutRequest;
import com.springboot.project.clone.Dto.Subscriptiom.CheckoutResponse;
import com.springboot.project.clone.Dto.Subscriptiom.PortalResponse;
import com.springboot.project.clone.Entity.Plan;
import com.springboot.project.clone.Entity.User;
import com.springboot.project.clone.Error.ResourceNotFoundException;
import com.springboot.project.clone.Repository.PlanRepository;
import com.springboot.project.clone.Repository.UserRepository;
import com.springboot.project.clone.Security.AuthUtil;
import com.springboot.project.clone.Services.PaymentProcessor;
import com.stripe.exception.StripeException;
import com.stripe.model.StripeObject;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;

import java.util.Map;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StripePaymentProcessor implements PaymentProcessor {
    private final AuthUtil authUtil;
    private final PlanRepository planRepository;
    private final UserRepository userRepository;
//    @Value("${client.url}")
//    private String frontendUrl;
    @Value("${client.url}")
    private String frontendUrl;

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest checkoutRequest) {
        Long userId = authUtil.getCurrentUserId();
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("userId", userId.toString()));
        Plan plan = planRepository.findById(checkoutRequest.planId())
                .orElseThrow(() -> new ResourceNotFoundException("Plan", checkoutRequest.planId().toString()));
        var params = SessionCreateParams.builder()
                .addLineItem(
                        SessionCreateParams.LineItem.builder().setPrice(plan.getStripePriceId()).setQuantity(1L).build())
                .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                .setSubscriptionData( new SessionCreateParams.SubscriptionData.Builder()
                        .setBillingMode(SessionCreateParams.SubscriptionData.BillingMode.builder()
                                .setType(SessionCreateParams.SubscriptionData.BillingMode.Type.FLEXIBLE)
                                .build())
                        .build())
                .setSuccessUrl(frontendUrl + "/success.html?session_id={CHECKOUT_SESSION_ID}")
                .setCancelUrl(frontendUrl + "/cancel.html")
                .putMetadata("userId",userId.toString())
                .putMetadata("planId",plan.getId().toString());
        try {
            String stripeCustomerId = user.getStripeCustomerId();
            if(stripeCustomerId == null || stripeCustomerId.isEmpty()) {
                params.setCustomerEmail(user.getUsername());
            }else{
                params.setCustomer(stripeCustomerId);  ;
            }
            // Making Api call to the Stripe Api
            Session session = Session.create(params.build());
            return new CheckoutResponse(session.getUrl());
        } catch(StripeException e){
            throw new RuntimeException(e);

        }

    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }

    @Override
    public void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata) {

    }
}
