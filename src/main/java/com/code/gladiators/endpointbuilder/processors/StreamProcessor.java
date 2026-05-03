package com.code.gladiators.endpointbuilder.processors;

import com.code.gladiators.endpointbuilder.models.DataAndConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;



import static com.code.gladiators.endpointbuilder.utilities.Constants.DOWN_STREAM_ENDPOINT_HEADER;
import static com.code.gladiators.endpointbuilder.utilities.Constants.DOWN_STREAM_ENDPOINT_SCHEDULE_HEADER;

@Slf4j
public class StreamProcessor implements Processor {
    @Override
    public void process(Exchange exchange) {
        DataAndConfiguration dataAndConfiguration = (DataAndConfiguration) exchange.getIn().getBody();
        log.debug("Parse Exchange in Processor {}, {}",dataAndConfiguration, exchange.getIn().getBody());
        exchange.getIn().setHeader(DOWN_STREAM_ENDPOINT_HEADER, dataAndConfiguration.getEndpointConfiguration().getProtocol());
        exchange.getIn().setHeader(DOWN_STREAM_ENDPOINT_SCHEDULE_HEADER, dataAndConfiguration.getEndpointConfiguration().getSchedule());
        exchange.getIn().setBody(null);
        log.debug("Updated Headers {}", exchange.getIn().getHeader(DOWN_STREAM_ENDPOINT_HEADER));

    }
}
