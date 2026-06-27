package com.retail.oms;

import au.com.dius.pact.provider.junit5.HttpTestTarget;
import au.com.dius.pact.provider.junit5.PactVerificationContext;
import au.com.dius.pact.provider.junit5.PactVerificationInvocationContextProvider;
import au.com.dius.pact.provider.junitsupport.Provider;
import au.com.dius.pact.provider.junitsupport.State;
import au.com.dius.pact.provider.junitsupport.loader.PactBroker;
import au.com.dius.pact.provider.junitsupport.loader.PactBrokerAuth;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;

@Provider("oms-provider")
@PactBroker(
        url = "https://fgs.pactflow.io",
        authentication = @PactBrokerAuth(token = "o6DTgfpRcVW0fAn8VqV8DQ")
)
class OmsProviderVerificationTest {

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void verify(PactVerificationContext context) {

        context.setTarget(new HttpTestTarget("localhost", 8080));

        context.verifyInteraction();
    }

    @State("order 123 exists")
    void orderExists() {
        System.out.println("Order 123 exists");
    }
}