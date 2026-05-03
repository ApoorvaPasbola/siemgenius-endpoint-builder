package com.code.gladiators.endpointbuilder.routes.endpoints.pull;

import com.code.gladiators.endpointbuilder.routes.endpoints.EndpointDecisionRoute;
import org.apache.camel.builder.endpoint.EndpointRouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

import static com.code.gladiators.endpointbuilder.utilities.Constants.*;

/**
 * @HttpEndpointRoute implements the pull based mechanism where client can request data from the generator
 * This class receives data from the {@link EndpointDecisionRoute }
 */
@Component
public class HttpEndpointRoute extends EndpointRouteBuilder {

    @Value("${com.code.gladiators.endpointbuilder.routes.pull.http.base-url:/simulated-data-endpoint}")
    private String baseUrl;
    @Override
    public void configure() {
        /*
          Basic Rest Configuration to use the Core-service Tomcat as the
          endpoint-service does not have any server of its own
         */
        restConfiguration()
                .component("servlet")
                .host("localhost")
                .port(8080);

        /*
          This endpoint is accessible as `http://localhost:8080/camel/${HTTP_ENDPOINT_BASE_URL}/data`
         */
        rest(this.baseUrl)
                .id(HTTP_ENDPOINT_ROUTE)
                .bindingMode(RestBindingMode.json)
                .get(HTTP_ENDPOINT_URI_DATAS)
                .produces("application/json")
                .to(GET_DATAS_FROM_CORE_ROUTE)
                .get(HTTP_ENDPOINT_URI_DATA)
                .produces("application/json")
                .to(GET_DATA_FROM_CORE_ROUTE);


        /*
          This endpoint returns a single Data.
          Accessible as `http://localhost:8080/camel/${HTTP_ENDPOINT_BASE_URL}/data`
         */
        from(GET_DATA_FROM_CORE_ROUTE)
                .id(GET_DATA_FROM_CORE_ID)
                .to(GET_DATAS_FROM_CORE_ROUTE)
                .process(exchange -> {
                    var responseDTO = exchange.getIn().getBody(List.class);
                    var randomData = responseDTO.get((int) (Math.random() * 10) % responseDTO.size());
                    exchange.getIn().setBody(randomData);
                })
                .log("Response Body ${body}");


        /*
          This endpoint return list of data
          Accessible as `http://localhost:8080/camel/${HTTP_ENDPOINT_BASE_URL}/datas`
         */
        from(GET_DATAS_FROM_CORE_ROUTE)
                .id(GET_DATAS_FROM_CORE_ID)
                .to(http(CORE_SERVICE_NEW_MESSAGE_ENDPOINT).bridgeEndpoint(true))
                .unmarshal().json()
                .log("Data from Core ${body}");
    }

}
