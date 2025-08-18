package com.soham.selfteaching.camel;

import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.impl.engine.DefaultProducerTemplate;

import java.util.Scanner;

public class DirectEndPointExample {
    public static void main(String[] args) {
        System.out.println("Main.directExample");
        try (CamelContext camelContext = new DefaultCamelContext()) {

            camelContext.addRoutes(new RouteBuilder() {
                @Override
                public void configure() {
                    from("direct:start")
                            .log("Start end point...${body}");




                }
            });

            camelContext.start();

            System.out.println("Camel context started. Press Enter to stop...");
            String p=null;
            ProducerTemplate producerTemplate=new DefaultProducerTemplate(camelContext);
            producerTemplate.start();
            while(!( p = new Scanner(System.in).nextLine()).isBlank()){
                    producerTemplate.sendBody("direct:start",p);
            }
            producerTemplate.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
