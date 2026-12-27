package dev.marwen.agent;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.ai.support.ToolCallbacks;

class FactureOutilsTest {

    @Test
    void leModelePeutAppelerChercherFacture() {
        var outil = Arrays.stream(ToolCallbacks.from(new FactureOutils(question -> true)))
                .filter(o -> o.getToolDefinition().name().equals("chercherFacture"))
                .findFirst()
                .orElseThrow();

        var resultat = outil.call("{\"numero\":\"F-2026-001\"}");

        assertThat(resultat).contains("Dupont SARL", "1250.00", "IMPAYEE");
    }

    @Test
    void sansAccordRienNeChange() {
        var outils = new FactureOutils(question -> false);

        outils.marquerPayee("F-2026-001");

        assertThat(outils.chercherFacture("F-2026-001").statut()).isEqualTo("IMPAYEE");
    }

    @Test
    void avecAccordLaFactureEstPayee() {
        var outils = new FactureOutils(question -> true);

        outils.marquerPayee("F-2026-001");

        assertThat(outils.chercherFacture("F-2026-001").statut()).isEqualTo("PAYEE");
    }
}