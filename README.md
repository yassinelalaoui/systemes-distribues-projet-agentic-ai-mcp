# Projet de synthèse — GLSID

Ce projet réunit deux parties qui se complètent : des services Spring pour gérer des clients et des comptes bancaires, puis un agent conversationnel capable d’interroger ces services. Une petite interface Angular permet de parcourir les données et d’essayer le chat.

## Dépôt GitHub

Le code est hébergé dans le dépôt privé [systemes-distribues-projet-agentic-ai-mcp](https://github.com/yassinelalaoui/systemes-distribues-projet-agentic-ai-mcp).

## Les services

Chaque module a une responsabilité précise. Cette séparation permet de lancer les composants indépendamment et de suivre les échanges entre eux.

| Module | Rôle | Port |
| --- | --- | ---: |
| `discovery-service` | Registre Eureka | 8761 |
| `config-server` | Configuration partagée | 8888 |
| `customer-service` | API clients, base H2 et serveur MCP | 8056 |
| `ebank-service` | API des comptes, appel OpenFeign vers Customer et serveur MCP | 8057 |
| `gateway` | Passerelle vers les API des services | 9999 |
| `ebankbot` | Agent Spring AI, client MCP et adaptateurs Telegram/Discord | 8058 |
| `frontend/` | Interface Angular | 4200 |

Le projet utilise Java 21, Spring Boot 3.5.10, Spring Cloud 2025.0.3 et Spring AI 1.1.6. Le client MCP WebFlux communique avec les deux serveurs en Streamable HTTP (SDK MCP Java 0.18.2). Les comptes de démonstration reçoivent un identifiant UUID et une date de création générés par le service.

## Lancer le projet

Depuis ce dossier, commencez par construire les modules Java :

```powershell
mvn -DskipTests package
```

Démarrez ensuite les services dans des terminaux distincts, dans cet ordre : Discovery, Config, Customer, EBank, Gateway et enfin EBankBot. Attendez que chaque service ait terminé son démarrage avant de lancer le suivant. Par exemple :

```powershell
mvn -pl discovery-service spring-boot:run
```

La même commande fonctionne en remplaçant `discovery-service` par `config-server`, `customer-service`, `ebank-service`, `gateway` ou `ebankbot`.

Pour lancer l’interface web :

```powershell
cd frontend
npm ci
npm start
```

Telegram et Discord sont facultatifs. Leurs paramètres se fournissent par variables d’environnement, comme indiqué dans `.env.example`. Aucun secret réel n’est conservé dans les fichiers du projet ou dans Git.

## Quelques adresses utiles

- Eureka : <http://localhost:8761>
- Swagger Customer : <http://localhost:8056/swagger-ui.html>
- Swagger EBank : <http://localhost:8057/swagger-ui.html>
- Clients par le Gateway : `GET http://localhost:9999/customer-service/customers`
- Comptes par le Gateway : `GET http://localhost:9999/ebank-service/accounts`
- Comptes d’un client : `GET http://localhost:9999/ebank-service/accounts/customer/1`
- Configuration EBank : `GET http://localhost:8888/ebank-service/default`
- Serveurs MCP Customer et EBank : `http://localhost:8056/mcp` et `http://localhost:8057/mcp`
- Chat et réponse en flux : `GET http://localhost:8058/chat?query=...` et `GET http://localhost:8058/chat/stream?query=...`

Customer et EBank exposent également leur console H2 sur `/h2-console`. Ces bases sont en mémoire : elles repartent des données de démonstration à chaque redémarrage.

## Configuration de l’agent

Pour obtenir une réponse du modèle, configurez `OPENAI_API_KEY` dans l’environnement local. Le nom du modèle se règle avec `OPENAI_MODEL` (par défaut `gpt-4o-mini`). Les adaptateurs Telegram et Discord peuvent être activés avec `TELEGRAM_BOT_ENABLED=true` et `TELEGRAM_BOT_TOKEN`, ou avec `DISCORD_BOT_ENABLED=true` et `DISCORD_BOT_TOKEN`. Gardez ces valeurs dans l’environnement local; ne les ajoutez pas au dépôt.

## État des vérifications

La compilation Maven des six applications Spring Boot et la compilation de l’interface Angular ont réussi. Lors de l’essai intégré, Discovery, Config, Customer, EBank et EBankBot ont démarré ensemble; leurs cinq contrôles de santé ont répondu `UP`, et les deux clients MCP ont terminé leur initialisation.

Les routes REST, le routage Gateway, les données initiales, Eureka, Config Server, OpenFeign et les outils MCP ont également été vérifiés. Les tests automatisés ont été sautés pendant la compilation. La réponse réelle du modèle OpenAI reste à vérifier après configuration d’une clé dans l’environnement local; le démarrage et l’initialisation MCP ont, eux, été confirmés sans cette clé.
