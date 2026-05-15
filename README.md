# Cassandra Local Setup

## 1. Subindo Cassandra no Docker

```bash
docker run --name cassandra-local \
-p 9042:9042 \
-e MAX_HEAP_SIZE=256M \
-e HEAP_NEWSIZE=64M \
-d cassandra:4.1
```

Verificar logs:

```bash
docker logs -f cassandra-local
```

Esperar até aparecer algo parecido com:

```txt
Startup complete
```

---

# 2. Conectando no Cassandra

Abrir terminal CQL:

```bash
docker exec -it cassandra-local cqlsh
```

---

# 3. Criando Keyspace

```sql
CREATE KEYSPACE twitter
WITH replication = {
  'class': 'SimpleStrategy',
  'replication_factor': 1
};
```

Selecionar keyspace:

```sql
USE twitter;
```

---

# 4. Criando Tabelas

## tweets_by_user

```sql
CREATE TABLE tweets_by_user (
    user_id UUID,
    created_at TIMESTAMP,
    tweet_id UUID,
    user_name TEXT,
    content TEXT,
    likes_count INT,
    is_deleted BOOLEAN,

    PRIMARY KEY (user_id, created_at)
)
WITH CLUSTERING ORDER BY (created_at DESC);
```

## tweets_by_id

```sql
CREATE TABLE tweets_by_id (
    tweet_id UUID PRIMARY KEY,
    user_id UUID,
    created_at TIMESTAMP,
    user_name TEXT,
    content TEXT,
    likes_count INT,
    is_deleted BOOLEAN
);
```

## likes_by_tweet

```sql
CREATE TABLE likes_by_tweet (
    tweet_id UUID,
    user_id UUID,
    liked_at TIMESTAMP,

    PRIMARY KEY (tweet_id, user_id)
);
```

---

# 5. Inserindo Dados

```sql
INSERT INTO tweets_by_id (
    tweet_id,
    user_id,
    created_at,
    user_name,
    content,
    likes_count,
    is_deleted
)
VALUES (
    uuid(),
    uuid(),
    toTimestamp(now()),
    'gabisk8',
    'hello cassandra',
    0,
    false
);
```

---

# 6. Rodando Queries

Buscar tweet por ID:

```sql
SELECT *
FROM tweets_by_id
LIMIT 1;
```

Buscar timeline de usuário:

```sql
SELECT *
FROM tweets_by_user
WHERE user_id = 11111111-1111-1111-1111-111111111111;
```

Buscar likes de um tweet:

```sql
SELECT *
FROM likes_by_tweet
WHERE tweet_id = 11111111-1111-1111-1111-111111111111;
```

---

# 7. Conectando via Java

Dependency Maven:

```xml
<dependency>
    <groupId>com.datastax.oss</groupId>
    <artifactId>java-driver-core</artifactId>
    <version>4.17.0</version>
</dependency>
```

Exemplo básico:

```java
try (CqlSession session =
             CqlSession.builder()
                     .addContactPoint(
                             new InetSocketAddress(
                                     "127.0.0.1",
                                     9042
                             )
                     )
                     .withLocalDatacenter("datacenter1")
                     .withKeyspace("twitter")
                     .build()) {

    System.out.println("connected");
}
```

---

# Observações

* Cassandra é modelado baseado em queries/access patterns.
* É comum duplicar dados em múltiplas tabelas.
* Feed/timeline geralmente aceita eventual consistency.
* Redis normalmente entra como camada de cache/hot timeline.
* Kafka/event-driven architecture ajuda em fanout e projeções assíncronas.
