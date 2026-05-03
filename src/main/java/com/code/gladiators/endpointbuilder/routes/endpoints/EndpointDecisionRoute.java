package com.code.gladiators.endpointbuilder.routes.endpoints;

import com.code.gladiators.endpointbuilder.processors.StreamProcessor;
import com.code.gladiators.endpointbuilder.routes.MessageListenerRoute;
import org.apache.camel.builder.endpoint.EndpointRouteBuilder;
import org.springframework.stereotype.Component;

import static com.code.gladiators.endpointbuilder.utilities.Constants.*;
import static com.code.gladiators.endpointbuilder.utilities.Constants.DOWN_STREAM_ENDPOINTS.KAFKA_ENDPOINT;

/**
 * This Route receives value from the {@link  MessageListenerRoute}
 *
 * @EndpointDecesionRoute decides based on the message body to which downstream service we need to publish the data on
 * For All push based down-stream services ( kafka , websocket ... ) we add condition here
 * Pull based serves ( http ) can pull form the core-service on request based through the endpoint-builder HTTP endpoint
 */
@Component
public class EndpointDecisionRoute extends EndpointRouteBuilder {
    @Override
    public void configure() throws Exception {
        from(direct(ENDPOINT_DECISION_ROUTE))
                .id(ENDPOINT_DECISION_ROUTE)
                .log("Message at Endpoint Decision Route")
                .choice()
                    .when(header(DOWN_STREAM_ENDPOINT_HEADER).contains(KAFKA_ENDPOINT.label))
                        .to(direct(KAFKA_ENDPOINT_ROUTE));
    }
}
