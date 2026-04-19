package com.mybank.bankService.goingHomeProcess;

import com.mybank.bankService.goingHomeProcess.util.AbstractTestBase;
import com.mybank.bankService.model.Client;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.camunda.bpm.dmn.engine.DmnDecision;
import org.camunda.bpm.dmn.engine.DmnDecisionRequirementsGraph;
import org.camunda.bpm.dmn.engine.DmnDecisionTableResult;
import org.camunda.bpm.dmn.engine.DmnEngine;
import org.camunda.bpm.dmn.engine.impl.DefaultDmnEngineConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

@DisplayName("Test for Going some process (DMN Table)")
@ExtendWith(MockitoExtension.class)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChooseTransportToHomeTest extends AbstractTestBase {

    DmnEngine dmnEngine;
    DmnDecision dmnDecision;



    @BeforeEach
    public void setup(){
        dmnEngine = new DefaultDmnEngineConfiguration().buildEngine();

        var resourceAsStream = getClass().getClassLoader().getResourceAsStream("dmn/choose-transport-to-home-dmn.dmn");
        assertNotNull(resourceAsStream,"DMN file is not found!");

        var dmnDecisionRequirementsGraph = dmnEngine.parseDecisionRequirementsGraph(resourceAsStream);
        dmnDecision = dmnDecisionRequirementsGraph.getDecision("choose-transport-to-home-dmn");
    }

    public static Stream<Arguments> clientTransportProvider() {
        return Stream.of(
                Arguments.arguments(CLIENT_MONEY_0, "walking"),
                Arguments.arguments(CLIENT_MONEY_9, "walking"),
                Arguments.arguments(CLIENT_MONEY_10, "walking"),
                Arguments.arguments(CLIENT_MONEY_10_1, "cityBus"),
                Arguments.arguments(CLIENT_MONEY_20, "cityBus"),
                Arguments.arguments(CLIENT_MONEY_30, "metro"),
                Arguments.arguments(CLIENT_MONEY_40, "taxi"),
                Arguments.arguments(CLIENT_MONEY_41, "rentCar")
        );
    }

    @DisplayName("testDMNDecision() should return correct 'transport' in different input case ")
    @ParameterizedTest
    @MethodSource("clientTransportProvider")
    void testDMNDecision(Client client,String transport){

        Map<String,Object> variables = new HashMap<>();
        variables.put("client",client);

        var dmnDecisionRuleResults = dmnEngine.evaluateDecisionTable(dmnDecision, variables);

        assertNotNull(dmnDecisionRuleResults);
        assertEquals(transport,dmnDecisionRuleResults.getSingleResult().getEntry("transport"));

    }

}
