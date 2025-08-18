package com.soham.selfteaching.camel;

import com.fasterxml.jackson.core.type.TypeReference;
import com.soham.selfteaching.camel.model.Student;
import org.apache.camel.CamelContext;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.jackson.ListJacksonDataFormat;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.impl.engine.DefaultProducerTemplate;
import org.apache.camel.model.dataformat.JsonLibrary;

import java.util.Scanner;

public class UnmashalJsonExample {
    public static void main(String[] args) {

        try (CamelContext camelContext = new DefaultCamelContext()) {

            camelContext.addRoutes(new RouteBuilder() {
                @Override
                public void configure() {
                    from("file:src/data/input?noop=true")
                            .routeId("unmarshalJsonRoute")
                            .log("Reading file...${header.CamelFileName}")
                            .unmarshal()
//                            .json(JsonLibrary.Jackson, Student.class)
                            .json(JsonLibrary.Jackson, Student[].class)
                            .split()
                            .body()
                            .log("Start end point...${body}");






                }
            });

            camelContext.start();

            System.out.println("Camel context started. Press Enter to stop...");
            new Scanner(System.in).nextLine(); // Keep the application running until Enter is pressed

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
