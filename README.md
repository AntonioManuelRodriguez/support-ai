# SupportAI

Asistente de atención al cliente con IA para empresas. La empresa sube sus documentos (preguntas frecuentes, políticas de envío, devoluciones, garantías) y el asistente responde a sus clientes usando **solo esa información**. Si no sabe algo o el cliente quiere hablar con una persona, crea un ticket para un agente humano.

Como empresa de ejemplo se usa una tienda online de recambios y accesorios de coche.

> **Estado:** en desarrollo, Fase 1 de 12 (proyecto base).

## Funcionalidades previstas

- Chat con IA que responde con los documentos de la empresa e indica sus fuentes (RAG)
- Base de conocimiento: subir PDF, Word o texto
- Acciones reales: consultar pedidos, iniciar devoluciones, comprobar compatibilidad de piezas
- Paso a agente humano con tickets
- Widget de chat para cualquier web y panel para los agentes
- Estadísticas de uso y de satisfacción

## Stack

| Parte | Tecnología |
|---|---|
| Lenguaje | Java 25 |
| Framework | Spring Boot 4.2 + Spring AI 2.1 |
| Base de datos | PostgreSQL + pgvector |
| Migraciones | Flyway |
| Modelo de IA | Ollama en local (`llama3.2` + `nomic-embed-text`) |
| Contenedores | Docker Compose |
| Build | Maven (con Maven Wrapper) |

## Requisitos

- JDK 25
- Docker
- [Ollama](https://ollama.com) con los modelos descargados:
  ```bash
  ollama pull llama3.2
  ollama pull nomic-embed-text
  ```

## Cómo arrancarlo

```bash
git clone https://github.com/AntonioManuelRodriguez/support-ai.git
cd support-ai
./mvnw spring-boot:run
```

En Windows, usa `mvnw.cmd` en lugar de `./mvnw`.

> La base de datos con Docker Compose se añadirá durante la Fase 1.

## Organización

El desarrollo se divide en 12 fases, cada una con su [issue](https://github.com/AntonioManuelRodriguez/support-ai/issues) y su pull request.

## Autor

**Antonio Manuel Rodríguez Palenzuela**, estudiante de DAM.
