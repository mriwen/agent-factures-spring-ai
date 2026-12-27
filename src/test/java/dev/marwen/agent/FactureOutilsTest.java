package dev.marwen.agent;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.ai.support.ToolCallbacks;

class FactureOutilsTest {

    @Test
    void leModelePeutAppelerChercherFacture() {
        var outil = ToolCallbacks.from(new FactureOutils())[0];

        var resultat = outil.call("{\"numero\":\"F-2026-001\"}");

        assertThat(resultat).contains("Dupont SARL", "1250.00", "IMPAYEE");
    }
}