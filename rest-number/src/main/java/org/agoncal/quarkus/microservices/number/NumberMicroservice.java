package org.agoncal.quarkus.microservices.number;


import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import org.eclipse.microprofile.openapi.annotations.ExternalDocumentation;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@ApplicationPath("/")
@OpenAPIDefinition(
        info = @Info(title = "Microservice pour gestion des nombres isbn", version = "1.0",
        contact = @Contact(name="@yaltech")),
        externalDocs = @ExternalDocumentation(url ="https://google.fr"),
        tags = {
                @Tag(name="api", description = "Public Api"),
                @Tag(name="numbers", description = "numbers info")
        }

)
public class NumberMicroservice  extends Application {
}
