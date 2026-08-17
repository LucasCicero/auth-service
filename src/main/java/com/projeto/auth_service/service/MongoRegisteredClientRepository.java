package com.projeto.auth_service.service;

import com.projeto.auth_service.repository.OAuthClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MongoRegisteredClientRepository
        implements RegisteredClientRepository {

    private final OAuthClientRepository repository;

    @Override
    public void save(RegisteredClient registeredClient) {

        var client = repository
                .findByClientId(registeredClient.getClientId())
                .orElseGet(com.projeto.auth_service.model.OAuthClient::new);

        client.setId(registeredClient.getId());
        client.setClientId(registeredClient.getClientId());
        client.setClientSecret(registeredClient.getClientSecret());

        client.setScopes(
                registeredClient.getScopes()
                        .stream()
                        .toList()
        );

        client.setGrantTypes(
                registeredClient.getAuthorizationGrantTypes()
                        .stream()
                        .map(AuthorizationGrantType::getValue)
                        .toList()
        );

        client.setEnabled(true);

        repository.save(client);
    }

    @Override
    public RegisteredClient findById(String id) {

        return repository.findById(id)
                .map(this::toRegisteredClient)
                .orElse(null);
    }

    @Override
    public RegisteredClient findByClientId(String clientId) {

        return repository.findByClientId(clientId)
                .map(this::toRegisteredClient)
                .orElse(null);
    }

    private RegisteredClient toRegisteredClient(
            com.projeto.auth_service.model.OAuthClient client) {

        var builder = RegisteredClient.withId(
                client.getId() != null
                        ? client.getId()
                        : UUID.randomUUID().toString()
        );

        builder
                .clientId(client.getClientId())
                .clientSecret(client.getClientSecret())
                .clientAuthenticationMethod(
                        ClientAuthenticationMethod.CLIENT_SECRET_BASIC
                );

        client.getGrantTypes()
                .forEach(grant ->
                        builder.authorizationGrantType(
                                new AuthorizationGrantType(grant)
                        )
                );

        client.getScopes()
                .forEach(builder::scope);

        return builder.build();
    }
}
