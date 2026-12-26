package dev.marwen.agent;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class FactureOutils {

    public record Facture(String numero, String client, BigDecimal montantTtc, String statut) {}

    private final Map<String, Facture> factures = Map.of(
            "F-2026-001", new Facture("F-2026-001", "Dupont SARL", new BigDecimal("1250.00"), "IMPAYEE"),
            "F-2026-002", new Facture("F-2026-002", "Martin SAS", new BigDecimal("480.50"), "PAYEE"));

    @Tool(description = "Cherche une facture par son numéro : client, montant TTC en euros et statut")
    public Facture chercherFacture(@ToolParam(description = "Numéro de facture, ex. F-2026-001") String numero) {
        System.out.println(">> outil appelé : chercherFacture(" + numero + ")");
        return factures.get(numero);
    }
}