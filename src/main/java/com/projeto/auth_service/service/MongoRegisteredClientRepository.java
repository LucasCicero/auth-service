package com.projeto.auth_service.service;

import com.projeto.auth_service.repository.OAuthClientRepository;
import com.projeto.auth_service.model.OAuthClient;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MongoRegisteredClientRepository implements RegisteredClientRepository {

    private final OAuthClientRepository repository;

    @Override
    public void save(RegisteredClient registeredClient) {
        OAuthClient client = repository.findByClientId(registeredClient.getClientId())
                .orElse(new OAuthClient());
        client.setId(registeredClient.getId());
        client.setClientId(registeredClient.getClientId());
        client.setClientSecret(registeredClient.getClientSecret());
        client.setScopes(registeredClient.getScopes().stream().toList());
        client.setGrantTypes(registeredClient.getAuthorizationGrantTypes()
                .stream().map(grant -> grant.getValue()).toList());
        client.setEnabled(true);
        repository.save(client);
    }

    @Override
    public RegisteredClient findById(String id) {
        return repository.findById(id).map(this::toRegisteredClient).orElse(null);
    }

    @Override
    public RegisteredClient findByClientId(String clientId) {
        return repository.findByClientId(clientId).map(this::toRegisteredClient).orElse(null);
    }

    private RegisteredClient toRegisteredClient(OAuthClient client) {
        return RegisteredClient.withId(client.getId())
                .clientId(client.getClientId())
                .clientSecret(client.getClientSecret())
                .scopes(scopes -> scopes.addAll(client.getScopes()))
                .authorizationGrantTypes(grants -> client.getGrantTypes()
                        .forEach(grant -> grants.add(new AuthorizationGrantType(grant))))
                .build();
    }
}