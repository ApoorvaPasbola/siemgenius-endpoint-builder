package com.code.gladiators.endpointbuilder.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Map;

@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Customization
{
    String path;
    boolean fixed;
    Formula formula;
    Map<String, Object> arguments;

    public enum Formula
    {
        INDEX,
        ENUM_UNIQUE,
        RANGE,
        ENUM,
        CURRENT_TIME,
        EXPRESSION,
        GENAI,
        BOOLEAN
    }


}
