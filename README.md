# Agent factures (Spring AI)

Un petit agent en Java : Claude répond à des questions sur des factures en appelant du code Java.

Spring Boot 4.2, Spring AI 2.1, Java 21, modèle `claude-haiku-5-5`. Les données sont fictives.

## Comment ça marche

```mermaid
sequenceDiagram
    participant App as Application Java
    participant Claude
    App->>Claude: question + description de l'outil
    Claude->>App: appelle chercherFacture("F-2026-001")
    App->>App: exécute la méthode Java
    App->>Claude: résultat (client, montant, statut)
    Claude->>App: réponse en français
```

Le modèle ne fait que demander : c'est l'application qui exécute et garde le contrôle.

## Lancer

Avec Java 21, Maven et une clé API Anthropic dans la variable `ANTHROPIC_API_KEY` :

```
mvn spring-boot:run
```

```
>> outil appelé : marquerPayee(F-2026-001)
Marquer F-2026-001 (1250.00 EUR) comme payée ? (o/N) n
La facture F-2026-001 n'a pas été marquée comme payée : l'application indique que l'action a été refusée lors de la confirmation, donc rien n'a été modifié.
```

`marquerPayee` modifie les données : le code exige une confirmation, quoi que demande le modèle.
## Serveur MCP

Les mêmes outils sont exposés en MCP, pour Claude Code ou un autre client :

```
mvn spring-boot:run "-Dspring-boot.run.profiles=mcp"
```

Le fichier `.mcp.json` pointe sur `http://127.0.0.1:8077/mcp`. La confirmation `(o/N)` reste demandée par le serveur.

## Tests

`mvn test` tourne sans clé et sans appeler le modèle.