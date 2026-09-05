package com.projeto.auth_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "oauth_clients")
public class OAuthClient {

    @Id
    private String id;

    @Indexed(unique = true)
    private String clientId;

    private String clientSecret;

    private List<String> scopes;

    private List<String> grantTypes;

    private List<String> roles;

    private boolean enabled;
}
