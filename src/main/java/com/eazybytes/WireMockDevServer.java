package com.eazybytes;

import com.github.tomakehurst.wiremock.WireMockServer;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;


public class WireMockDevServer
{
    public static void main(String[] args) {

        WireMockServer server = new WireMockServer(
                options()
                        .port(9000)
                        .usingFilesUnderClasspath("wiremock")
        );

        server.start();
        System.out.println("WireMock DEV running at http://localhost:9000");
    }
}
