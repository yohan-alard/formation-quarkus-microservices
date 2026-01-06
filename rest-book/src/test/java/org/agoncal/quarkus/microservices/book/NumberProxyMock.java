package org.agoncal.quarkus.microservices.book;

import io.quarkus.test.Mock;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Mock
@RestClient
public class NumberProxyMock implements NumberProxy{

    @Override
    public IsbnTirtheen generateIsnbNumber(){
        return new IsbnTirtheen("13-123");
    }
}
