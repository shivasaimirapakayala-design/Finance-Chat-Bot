package com.example;

import com.ibm.cloud.cloudant.v1.Cloudant;
import com.ibm.cloud.cloudant.v1.model.PostFindOptions;
import com.ibm.cloud.cloudant.v1.model.PostFindResponse;
import com.ibm.cloud.sdk.core.security.BasicAuthenticator;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class CloudantService {
    private final Cloudant client;

    public CloudantService() {
        String username = System.getenv("CLOUDANT_USERNAME");
        String password = System.getenv("CLOUDANT_PASSWORD");
        String url = System.getenv("CLOUDANT_URL");

        BasicAuthenticator authenticator = new BasicAuthenticator(username, password);
        client = new Cloudant(authenticator);
        client.setServiceUrl(url);
    }

    public boolean authenticateUser(String username, String password) {
        PostFindOptions options = new PostFindOptions.Builder("users")
                .selector(Map.of("username", username, "password", password))
                .build();

        PostFindResponse response = client.postFind(options).execute().getResult();
        return !response.getDocs().isEmpty();
    }
}
