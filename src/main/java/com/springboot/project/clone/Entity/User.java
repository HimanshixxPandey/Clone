package com.springboot.project.clone.Entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "users")
public class User implements UserDetails {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String username;
     String password;
     String name;
     @CreationTimestamp
     Instant createdAt;
     @UpdateTimestamp
     Instant updatedAt;
     Instant deletedAt;
     @Column(unique = true)
     String stripeCustomerId;

     @Override
     public Collection<? extends GrantedAuthority> getAuthorities() {
          return List.of();
     }
}
