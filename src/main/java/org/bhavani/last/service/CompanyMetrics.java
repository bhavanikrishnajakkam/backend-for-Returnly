package org.bhavani.last.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class CompanyMetrics {

    WebClient webClient;

    public CompanyMetrics(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://www.alphavantage.co").build();
    }

    @Value ("${alphavantage.api.key}")
    private String apikey;
    public String getcompanyMetrics(String symbol){
        String data=webClient.get().uri(uriBuilder -> uriBuilder.
                        path("/query").
                        queryParam("function","OVERVIEW").
                        queryParam("symbol",symbol).
                        queryParam("apikey",apikey).
                        build()).
                retrieve().
                bodyToMono(String.class).
                block();
        System.out.println("getcompanyMetrics"+data);
        System.out.println("got the data");
      return   data;
    }


}
