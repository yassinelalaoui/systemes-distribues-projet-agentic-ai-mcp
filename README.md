# Projet de synthèse — GLSID

Application de gestion de clients et de comptes bancaires bâtie autour de microservices Spring Cloud, d’un agent Spring AI et de plusieurs interfaces.

## Dépôt GitHub

Le dépôt privé est accessible à l’adresse <https://github.com/yassinelalaoui/systemes-distribues-projet-agentic-ai-mcp>.

## Architecture et ports

| Module | Rôle | Port |
| --- | --- | ---: |
| `discovery-service` | Registre de services Eureka | 8761 |
| `config-server` | Configuration native partagée | 8888 |
| `customer-service` | API clients, base H2 et serveur MCP | 8056 |
| `ebank-service` | API comptes, OpenFeign vers Customer et serveur MCP | 8057 |
| `gateway` | Passerelle REST vers les services découverts | 9999 |
| `ebankbot` | Agent Spring AI, client MCP et adaptateurs Telegram/Discord | 8058 |
| `frontend/` | Interface Angular | 4200 |

Java 21, Spring Boot 3.5.10, Spring Cloud 2025.0.3 et Spring AI 1.1.6 sont utilisés. Le chatbot emploie le client MCP WebFlux (SDK MCP Java 0.18.2) afin d’assurer l’initialisation Streamable HTTP avec les deux serveurs. Les comptes ont un identifiant UUID et une date de création générés côté service.

## Démarrer le projet

Depuis ce dossier, construire les services :

```powershell
mvn -DskipTests package
```

Dans des terminaux séparés, lancer les services dans cet ordre : Discovery, Config, Customer, EBank, Gateway, puis le chatbot. Laisser chaque service finir son démarrage avant de lancer le suivant. Par exemple :

```powershell
mvn -pl discovery-service spring-boot:run
```

Remplacer `discovery-service` par `config-server`, `customer-service`, `ebank-service`, `gateway` ou `ebankbot` dans chaque terminal. Les outils de messagerie sont facultatifs. Les secrets se configurent au moyen des variables d’environnement décrites dans `.env.example`; aucun secret réel n’est stocké dans le dépôt.

Pour l’interface web :

```powershell
cd frontend
npm ci
npm start
```

## Parcours de vérification

- Eureka : <http://localhost:8761>
- Swagger Customer : <http://localhost:8056/swagger-ui.html>
- Swagger EBank : <http://localhost:8057/swagger-ui.html>
- Clients via Gateway : `GET http://localhost:9999/customer-service/customers`
- Comptes via Gateway : `GET http://localhost:9999/ebank-service/accounts`
- Comptes d’un client : `GET http://localhost:9999/ebank-service/accounts/customer/1`
- Config Server : `GET http://localhost:8888/ebank-service/default`
- MCP Customer et EBank : `http://localhost:8056/mcp` et `http://localhost:8057/mcp`
- Chat simple et réponse en flux : `GET http://localhost:8058/chat?query=...` et `GET http://localhost:8058/chat/stream?query=...`

Les services Customer et EBank exposent aussi leur console H2 sur `/h2-console`. Les bases sont en mémoire et repartent des données de démonstration à chaque redémarrage.

## Configuration du chatbot

Le chatbot demande `OPENAI_API_KEY`. Le nom du modèle est configurable via `OPENAI_MODEL` (par défaut `gpt-4o-mini`). Pour activer les intégrations, définir `TELEGRAM_BOT_ENABLED=true` et `TELEGRAM_BOT_TOKEN`, ou `DISCORD_BOT_ENABLED=true` et `DISCORD_BOT_TOKEN`. Ces identifiants ne doivent pas être copiés dans les fichiers du projet ni dans GitHub.

## Validation actuelle

Le projet Maven contient six modules Spring Boot et le frontend Angular. Les modules Java et le build Angular ont compilé. Une validation intégrée vérifie les endpoints REST directs, le routage Gateway, les données initiales, Eureka, Config Server, OpenFeign et les outils MCP. Le démarrage simultané de Discovery, Config, Customer, EBank et du chatbot a été confirmé avec les cinq endpoints de santé à `UP`; les deux clients MCP ont terminé leur initialisation. L’appel du modèle OpenAI ne peut pas être validé tant que la clé fournie par l’utilisateur n’est pas configurée.
