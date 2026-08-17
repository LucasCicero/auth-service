package com.projeto.auth_service.config;

import com.projeto.auth_service.model.OAuthClient;
import com.projeto.auth_service.repository.OAuthClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class ClientDataConfig {

    private final OAuthClientRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner createClients() {

        return args -> {

            if (repository.findByClientId("reservation-service")
                    .isEmpty()) {

                repository.save(
                        OAuthClient.builder()
                                .id(UUID.randomUUID().toString())
                                .clientId("reservation-service")
                                .clientSecret(
                                        passwordEncoder.encode(
                                                "reservation-secret"
                                        )
                                )
                                .scopes(List.of(
                                        "hotel.read",
                                        "reservation.write"
                                ))
                                .grantTypes(List.of(
                                        "client_credentials"
                                ))
                                .roles(List.of(
                                        "RESERVATION"
                                ))
                                .enabled(true)
                                .build()
                );
            }

            if (repository.findByClientId("hotel-service")
                    .isEmpty()) {

                repository.save(
                        OAuthClient.builder()
                                .id(UUID.randomUUID().toString())
                                .clientId("hotel-service")
                                .clientSecret(
                                        passwordEncoder.encode(
                                                "hotel-secret"
                                        )
                                )
                                .scopes(List.of(
                                        "hotel.read",
                                        "hotel.write"
                                ))
                                .grantTypes(List.of(
                                        "client_credentials"
                                ))
                                .roles(List.of(
                                        "HOTEL"
                                ))
                                .enabled(true)
                                .build()
                );
            }
        };
    }
}
