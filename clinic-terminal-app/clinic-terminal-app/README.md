# Clinic Terminal App

Projeto Spring Boot (Java 17) com interface de terminal para CRUD de:
- Pacientes (usuários)
- Endereços (relacionados a pacientes)
- Consultas (vinculadas a pacientes) — permite confirmar, cancelar e reagendar.

Esta versão **não usa banco de dados**; os repositórios são implementados com listas em memória.

Para rodar:
```bash
mvn clean package
java -jar target/clinic-terminal-app-0.0.1-SNAPSHOT.jar
```

Use o menu no terminal para criar/editar/listar/remover entidades.
