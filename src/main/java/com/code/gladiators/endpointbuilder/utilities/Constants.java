package com.code.gladiators.endpointbuilder.utilities;

public final class Constants {
    /*
        Service Related Constants
     */
    public static final String DATA_POLLING_ROUTE = "DATA_POLLING_ROUTE";
    public static final String ENDPOINT_CONFIG_POLLING_ROUTE = "ENDPOINT_CONFIG_POLLING_ROUTE";
    public static final String ENDPOINT_DECISION_ROUTE = "ENDPOINT_DECISION_ROUTE";
    public static final String CORE_SERVICE_NEW_MESSAGE_ENDPOINT = "localhost:8080/api/v1/data";
    public static final String CORE_SERVICE_CONFIG_ENDPOINT = "localhost:8080/api/v1/configuration";
    public static final String GET_DATAS_FROM_CORE_ROUTE  = "direct:GET_DATAS_FROM_CORE";
    public static final String GET_DATA_FROM_CORE_ROUTE = "direct:GET_DATA_FROM_CORE";
    public static final String GET_DATA_FROM_CORE_ID  = "GET_DATA_FROM_CORE";
    public static final String GET_DATAS_FROM_CORE_ID  = "GET_DATAS_FROM_CORE";
    public static final String PRE_PROCESS_CONFIG_DATA  = "PRE_PROCESS_CONFIG_DATA";
    public static final int BUFFER_SIZE  = 20;

    public static final String DOWN_STREAM_ENDPOINT_HEADER = "downstream-endpoint";
    public static final String DOWN_STREAM_ENDPOINT_SCHEDULE_HEADER = "downstream-endpoint-schedule";

    /*
        Endpoint Specific Routes Constants
     */

    public enum DOWN_STREAM_ENDPOINTS{
        HTTP_ENDPOINT("http"),
        KAFKA_ENDPOINT("kafka");
        public final String label;

        private DOWN_STREAM_ENDPOINTS(String label){
            this.label = label;
        }
    }



    /*
        Push Based Routes Constants
     */

    public static final String HTTP_ENDPOINT_URI_BASE_URL = "/simulated-data-endpoint";
    public static final String HTTP_ENDPOINT_URI_DATAS = "/datas";
    public static final String HTTP_ENDPOINT_URI_DATA = "/data";
    public static final String HTTP_ENDPOINT_ROUTE = "HTTP_ENDPOINT_ROUTE";

    /*
        Pull Based Routes Constants
     */

    public static final String KAFKA_ENDPOINT_ROUTE = "KAFKA_ENDPOINT_ROUTE";


}
