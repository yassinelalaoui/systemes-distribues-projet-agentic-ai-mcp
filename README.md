# Projet de synthèse — Spring Cloud et Agentic AI

Projet de microservices de gestion de clients et de comptes bancaires, complété par un agent conversationnel Spring AI exposant les fonctions métier via MCP.

## Périmètre prévu

- **Partie 1 — services métier et plateforme :** Customer Service, EBank Service, communication OpenFeign, Discovery Service, Config Service et Spring Cloud Gateway; essais REST avec Postman et documentation Swagger/OpenAPI.
- **Partie 2 — agent et MCP :** agent EBank Chatbot basé sur Spring AI, outils MCP pour les opérations métier, interface Angular et essais par client REST, Telegram et Discord.
- Le détail d’implémentation sera ajusté après lecture des trois démonstrations vidéo et validation des versions compatibles.

## Arborescence de travail

```text
backend/       services Spring Boot et plateforme Spring Cloud
frontend/      client Angular
integrations/  clients Telegram/Discord et configuration de bot
infra/         lancement local et orchestration, si requis par les démonstrations
docs/          architecture et consignes d’exécution
```

## Prérequis initiaux

- Java 21 et Maven
- Node.js et npm pour Angular
- Docker uniquement si les démonstrations retiennent des services conteneurisés
- Accès à un fournisseur LLM configuré localement pour le chatbot

Les versions et commandes exactes seront précisées après l’analyse des consignes vidéo. Ne place aucune clé API dans les sources ni dans Git; les secrets devront être fournis par variables d’environnement locales.

## État

Le dépôt local est en cours de préparation. Aucun service métier n’est encore déclaré terminé.