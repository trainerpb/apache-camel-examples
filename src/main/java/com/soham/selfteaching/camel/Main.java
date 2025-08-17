package com.soham.selfteaching.camel;

import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;

import java.util.Scanner;

import static java.lang.ProcessBuilder.Redirect.to;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // This is the entry point of the application.
        // You can add your code here to run the application.
        System.out.println("Hello, Self Teaching Camel!");
//        basicFileExample();
//        basicDirectExample();
        httpExample();
    }

    private static void httpExample() {
        System.out.println("Main.httpExample");
        try (CamelContext camelContext = new DefaultCamelContext()) {

            camelContext.addRoutes(new RouteBuilder() {
                @Override
                public void configure() {
                    from("timer:fetchWeather?period=10000")
                            .log("Fetching weather data...")

                            .setHeader(Exchange.HTTP_METHOD, constant("GET"))
                            .to("https://jsonplaceholder.typicode.com/todos/1")
                            .bean(UpperCaseMessageConverter.class, "convertToUpperCase")

                            .log("Weather response: ${body}");


                }
            });

            camelContext.start();
            System.out.println("Camel context started. Press Enter to stop...");
            new Scanner(System.in).nextLine(); // Keep the application running until Enter is pressed
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // This method demonstrates a basic example of using Apache Camel with a direct endpoint.
    // It creates a Camel context, adds a route that listens to a direct endpoint,
    // and processes messages sent to that endpoint.
    // The route logs the received message and sends it to another direct endpoint.
    // The application keeps running until Enter is pressed.
    private static void basicDirectExample() {

        System.out.println("Main.basicDirectExample");
        try (CamelContext camelContext = new DefaultCamelContext()) {

            camelContext.addRoutes(new RouteBuilder() {
                @Override
                public void configure() {
                    from("timer:trigger?period=10000")
                            .setBody(simple("Hello, Camel! Current time is: ${date:now:yyyy-MM-dd HH:mm:ss}"))
                            .to("direct:step1");

                    from("direct:step1")
                            .log("Step 1: ${body}")
                            .to("direct:step2");

                    from("direct:step2")
                            .log("Step 2: ${body}")
                            .to("mock:result");

                }
            });

            camelContext.start();
            System.out.println("Camel context started. Press Enter to stop...");
            new Scanner(System.in).nextLine(); // Keep the application running until Enter is pressed
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void basicFileExample() {

            try(CamelContext camelContext=new DefaultCamelContext()){



                camelContext.addRoutes(new RouteBuilder() {
                    @Override
                    public void configure() {
                        from("file:src/data/input?move=processed&delay=10000&readLockCheckInterval=10000&readLockTimeout=10000&readLockMinLength=0")
                                .routeId("fileProcessingRoute")
                                .log("New file detected: ${file:name}")

                                .log(" Processing file: ${file:name}")

                                .to("file:src/data/output");
                    }
                });
                camelContext.start();
                new Scanner(System.in).nextLine(); // Keep the application running until Enter is pressed
            } catch (Exception e) {
                e.printStackTrace();
            }

        }



}