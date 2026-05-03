package com.code.gladiators.endpointbuilder.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

/**
 * Run time configuration for data generator
 */
@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Metadata implements Serializable {
    private int totalObjectCount;
    private int batchCount;
    private List<Customization> customizations;
}
