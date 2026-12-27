package dev.marwen.agent;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class FactureOutils {

    public record Facture(String numero, String client, BigDecimal montantTtc, String statut) {}

    private final Map<String, Facture> factures = new ConcurrentHashMap<>(Map.of(
            "F-2026-001", new Facture("F-2026-001", "Dupont SARL", new BigDecimal("1250.00"), "IMPAYEE"),
            "F-2026-002", new Facture("F-2026-002", "Martin SAS", new BigDecimal("480.50"), "PAYEE")));

    private final Confirmation confirmation;

    public FactureOutils(Confirmation confirmation) {
        this.confirmation = confirmation;
    }

    @Tool(description = "Cherche une facture par son numéro : client, montant TTC en euros et statut")
    public Facture chercherFacture(@ToolParam(description = "Numéro de facture, ex. F-2026-001") String numero) {
        System.out.println(">> outil appelé : chercherFacture(" + numero + ")");
        return factures.get(numero);
    }

    @Tool(description = "Marque une facture comme payée. L'application demande elle-même la confirmation.")
    public String marquerPayee(@ToolParam(description = "Numéro de facture") String numero) {
        System.out.println(">> outil appelé : marquerPayee(" + numero + ")");
        var facture = factures.get(numero);
        if (facture == null) {
            return "Facture introuvable";
        }
        if (!confirmation.accorder("Marquer " + numero + " (" + facture.montantTtc() + " EUR) comme payée ?")) {
            return "Refusé par l'utilisateur : rien n'a été modifié";
        }
        factures.put(numero, new Facture(numero, facture.client(), facture.montantTtc(), "PAYEE"));
        return "Facture marquée comme payée";
    }
}