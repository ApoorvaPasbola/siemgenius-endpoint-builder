package com.code.gladiators.endpointbuilder.routes.endpoints;

import org.apache.camel.Processor;
import org.apache.camel.builder.EndpointProducerBuilder;
import org.apache.camel.builder.endpoint.EndpointRouteBuilder;

import java.util.ArrayList;

public abstract class ServiceRouteBuilder<T extends EndpointProducerBuilder> extends EndpointRouteBuilder {


    @Override
    public void configure() throws Exception {
        from(direct(getEndpointRouteName()))
                .id(getEndpointRouteName())
                .log(String.format("Received at the %s EndPoint Route ${body}", getEndpointRouteName()))
                .process(exchange -> exchange.getIn().setBody(exchange.getIn().getBody(ArrayList.class).get(0)))
                .log(String.format("Sending Message to %s ${body}",getServiceName()))
                .process(transform())
                .to(getDownStreamEndpointConfig());
    }


    public abstract String getEndpointRouteName();

    public abstract String getServiceName();

    public abstract T getDownStreamEndpointConfig();

    public Processor transform(){
         return exchange -> {};
    }


}
