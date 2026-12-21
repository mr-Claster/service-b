package com.example.serviceb;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.logging.Logger;
import org.jboss.logging.MDC;

@Path("/api/message")
public class MessageResource {

    private static final Logger LOG = Logger.getLogger(MessageResource.class);

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public MessageResponse message() {
        String correlationId = String.valueOf(MDC.get(CorrelationIdFilter.MDC_KEY));
        LOG.infof("Serving /api/message");
        return new MessageResponse("service-b", "pong", correlationId);
    }
}
