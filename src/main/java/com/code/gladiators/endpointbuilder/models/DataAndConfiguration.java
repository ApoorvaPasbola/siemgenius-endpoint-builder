package com.code.gladiators.endpointbuilder.models;

import lombok.Data;

@Data
public class DataAndConfiguration
{
    private Metadata metadata;
    private Object sampleData;
    private EndpointConfiguration endpointConfiguration;
}
