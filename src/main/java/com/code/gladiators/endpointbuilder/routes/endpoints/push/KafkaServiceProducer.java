package com.code.gladiators.endpointbuilder.routes.endpoints.push;


import com.code.gladiators.endpointbuilder.routes.endpoints.ServiceRouteBuilder;
import com.code.gladiators.endpointbuilder.utilities.Constants;
import org.apache.camel.builder.endpoint.dsl.KafkaEndpointBuilderFactory;
import org.springframework.stereotype.Component;

@Component
public class KafkaServiceProducer extends ServiceRouteBuilder<KafkaEndpointBuilderFactory.KafkaEndpointBuilder> {
    @Override
    public String getEndpointRouteName() {
        return Constants.KAFKA_ENDPOINT_ROUTE;
    }

    @Override
    public String getServiceName() {
        return "Kafka";
    }

    @Override
    public KafkaEndpointBuilderFactory.KafkaEndpointBuilder getDownStreamEndpointConfig() {
        return kafka("test-topic").brokers("localhost:9092").clientId("siemGenius");
    }
}
