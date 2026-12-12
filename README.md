# Projet de synthèse — GLSID

Application de gestion de clients et de comptes bancaires composée de microservices Spring Cloud, d’un agent Spring AI avec des outils MCP et d’interfaces web et messagerie.

## Dépôt GitHub

Le dépôt privé de travail est disponible à l’adresse <https://github.com/yassinelalaoui/systemes-distribues-projet-agentic-ai-mcp>.

## Architecture suivie

- `customer-service` : API clients, persistance H2/JPA et serveur MCP Streamable HTTP.
- `ebank-service` : API comptes, appel OpenFeign au service clients et serveur MCP.
- `discovery-service` : registre Eureka.
- `config-server` : configuration externe centralisée.
- `gateway` : accès REST routé vers les services enregistrés.
- `ebankbot` : chatbot Spring AI, mémoire conversationnelle et client MCP.
- `frontend/` : interface Angular pour les clients, les comptes et le chat.
- `integrations/` : adaptateurs Telegram et Discord configurés par variables d’environnement.

Les microservices utilisent Java 21 et Spring Boot 3.5.10, comme dans les démonstrations. Spring Cloud 2025.0.x est la ligne compatible avec Spring Boot 3.5.x. Le chatbot suivra Spring AI 1.1.2, indiqué dans la transcription.

## Démarrage prévu

Chaque service pourra être lancé indépendamment avec Maven. L’ordre local de démarrage est Discovery, Config, Customer, EBank, chatbot puis Gateway. Les ports applicatifs des modules métier et de la passerelle seront alignés sur les démonstrations et documentés dans `docs/`.

La clé du fournisseur IA, les jetons de bot et les autres secrets doivent être fournis localement par variables d’environnement. Aucun secret réel ne doit être ajouté à Git.

## État du travail

Les six modules Maven compilent avec `mvn -DskipTests package`. Les services Customer et EBank contiennent les premières APIs REST/JPA et EBank communique avec Customer par OpenFeign. Le registre Eureka, le Config Server et la Gateway sont configurés. Les fonctions métier sont maintenant exposées en MCP Streamable HTTP; l’agent utilise le client MCP, une mémoire conversationnelle et un prompt système. Le travail continue avec la partie Angular, les connecteurs de messagerie et la validation des parcours.
