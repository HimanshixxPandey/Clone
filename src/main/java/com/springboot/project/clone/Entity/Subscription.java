package com.springboot.project.clone.Entity;

import com.springboot.project.clone.Enums.SubscriptionStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.Instant;


@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {
    Long id;
    User user;
    Plan plan;
    String stripeSubscriptionId;
    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Instant updatedAt;
    Instant deletedAt;
    SubscriptionStatus status;
    boolean cancelAtPeriodEnd = false;
}
