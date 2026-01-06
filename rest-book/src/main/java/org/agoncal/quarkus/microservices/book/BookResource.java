package org.agoncal.quarkus.microservices.book;

import jakarta.inject.Inject;
import jakarta.json.bind.JsonbBuilder;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.Instant;

@Path("/api/books")
@Tag(name = "Book Rest Endpoint")
public class BookResource {

    @Inject
    Logger logger;

    @RestClient
    NumberProxy numberProxy;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String hello() {

        return "Hello RESTEasy";
    }


    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Operation(
            summary = "create a book",
            description = "create a book with title author genre and year"
    )
    @Retry(maxRetries = 3, delay = 3000)
    @Fallback(fallbackMethod = "fallingBackcreateABook")
    public Response createABook(
            @FormParam("title") String title,
            @FormParam("author") String author,
            @FormParam("genre") String genre,
            @FormParam("year") int yearOfPublication
    ) {
        Book book = new Book();
        book.isbn13 = this.numberProxy.generateIsnbNumber().isbn13();
        book.title= title;
        book.author = author;
        book.yearOfPublication = yearOfPublication;
        book.genre = genre;
        book.creationDate = Instant.now();
        logger.info("new book: " + book);
        return Response.status(201).entity(book).build();
    }

    public Response fallingBackcreateABook(
           String title,
            String author,
           String genre,
           int yearOfPublication
    ) throws FileNotFoundException {
        Book book = new Book();
        book.isbn13 = "will be save later";
        book.title= title;
        book.author = author;
        book.yearOfPublication = yearOfPublication;
        book.genre = genre;
        book.creationDate = Instant.now();
        saveOnDisk(book);
        logger.info("new book: " + book);
        return Response.status(206).entity(book).build();
    }

    private void saveOnDisk(Book book) throws FileNotFoundException {
        String bookJson = JsonbBuilder.create().toJson(book);
        try (PrintWriter pw = new PrintWriter("book-"+ Instant.now().toEpochMilli()+".json")){
            pw.println(bookJson);
        }

    }
}
