package com.retail.pos;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.DslPart;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.PactSpecVersion;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(PactConsumerTestExt.class)

@PactTestFor(
        providerName = "oms-provider",
        pactVersion = PactSpecVersion.V4
)

public class PosOmsConsumerPactTest {

    @Pact(
            provider = "oms-provider",
            consumer = "pos-consumer"
    )
    V4Pact getOrder(PactDslWithProvider builder) {

        return builder

                .given("order 123 exists")

                .uponReceiving("a request for order 123")

                .path("/orders/123")
                .method("GET")

                .willRespondWith()

                .status(200)

                .matchHeader(
                        "Content-Type",
                        "application/json(;.*)?",
                        "application/json"
                )

                .body(orderBody())

                .toPact(V4Pact.class);
    }

    private DslPart orderBody() {

        return new PactDslJsonBody()

                .integerType("id", 123)

                .stringType("status", "CONFIRMED")

                .numberType("total", 42.0);

    }

    @Test

    @PactTestFor(
            pactMethod = "getOrder"
    )

    void getsOrder(MockServer mockServer) {

        Order order = new OmsClient(
                mockServer.getUrl()
        ).getOrder(123);

        assertEquals(
                "CONFIRMED",
                order.status()
        );

    }

}