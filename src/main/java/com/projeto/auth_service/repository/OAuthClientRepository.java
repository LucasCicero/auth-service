package com.projeto.auth_service.repository;

import com.projeto.auth_service.model.OAuthClient;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface OAuthClientRepository
        extends MongoRepository<OAuthClient, String> {

    Optional<OAuthClient> findByClientId(String clientId);

}
