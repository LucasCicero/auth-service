package com.projeto.auth_service.controller;

import com.projeto.auth_service.model.OAuthClient;
import com.projeto.auth_service.repository.OAuthClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class OAuthClientController {

    private final OAuthClientRepository repository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<OAuthClient> registerClient(@RequestBody OAuthClient client) {
        client.setClientSecret(passwordEncoder.encode(client.getClientSecret()));
        OAuthClient savedClient = repository.save(client);
        return ResponseEntity.ok(savedClient);
    }

    @GetMapping
    public ResponseEntity<List<OAuthClient>> listClients() {
        return ResponseEntity.ok(repository.findAll());
    }
}