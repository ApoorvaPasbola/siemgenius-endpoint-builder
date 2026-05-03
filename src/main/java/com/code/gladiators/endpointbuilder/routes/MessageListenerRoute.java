package com.code.gladiators.endpointbuilder.routes;

import com.code.gladiators.endpointbuilder.models.DataAndConfiguration;
import com.code.gladiators.endpointbuilder.processors.StreamProcessor;
import org.apache.camel.builder.endpoint.EndpointRouteBuilder;
import org.apache.camel.component.jackson.JacksonDataFormat;
import org.apache.camel.http.base.HttpOperationFailedException;
import org.springframework.stereotype.Component;

import static com.code.gladiators.endpointbuilder.utilities.Constants.*;


/**
 * @MessageListenerRoute listens for messages from the core-service forward it to other downstream services
 */
@Component
public class MessageListenerRoute extends EndpointRouteBuilder {

    // Message Publishing schedule to publish messages
    private int messagingSchedule = 1000;

    @Override
    public void configure() {

        onException(HttpOperationFailedException.class)
                .log("Exception while fetching Config from the Core ${body}");

        /*
            Fetch Config from the core service. Periodically gets the endopoint data from the core service
            Mainly the schedule and the downstream service endpoint.
        */
        from(timer(ENDPOINT_CONFIG_POLLING_ROUTE).period(this.messagingSchedule))
                .id(ENDPOINT_CONFIG_POLLING_ROUTE)
                .to(http(CORE_SERVICE_CONFIG_ENDPOINT))
                .log("Received Config From Core ${body}")
                .choice()
                .when(body().isNotNull())
                    .log("Sending to Preprocessor")
                    .to(direct(PRE_PROCESS_CONFIG_DATA))
                    .endChoice()
                .otherwise()
                    .to(log("No Config Received.Check if the Simulator is configured correctly or not"));

        /*
            Polls the mock data from the core service.
         */
        from(direct(DATA_POLLING_ROUTE))
                .id(DATA_POLLING_ROUTE)
                .log("Fetching Data From Core ${body}")
                .to(http(CORE_SERVICE_NEW_MESSAGE_ENDPOINT))
                .unmarshal().json()
                .log("Unmarsheld Response ${body}")
                .choice()
                .when(body().isNotNull())
                    .log("Forwarding the Data to the Required Route ${body} ")
                    .to(direct(ENDPOINT_DECISION_ROUTE)).endChoice()
                .otherwise()
                    .log("Empty body Received. Maybe the simulator is not yet configured");

        /*
            Unmarshal and updates Header for Protocol
         */
        from(direct(PRE_PROCESS_CONFIG_DATA))
                .id(PRE_PROCESS_CONFIG_DATA)
                .unmarshal().json(DataAndConfiguration.class)
                .process(new StreamProcessor())
                .log("Schedule and endpoint are ${headers.downstream-endpoint-schedule}, ${headers.downstream-endpoint} ")
                .delay(simple("${headers.downstream-endpoint-schedule}")).syncDelayed()
                .to(direct(DATA_POLLING_ROUTE));
    }
}


