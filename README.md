# BiblioJDBCL3

Application Java console avec JDBC pur et PostgreSQL[cite: 1, 2].

## Prérequis
- Java 17+ (JDK 21 utilisé)[cite: 1, 27]
- Maven[cite: 2]
- PostgreSQL 15+[cite: 1]

## Base de données
1. Créer la base `biblio_13` et l'utilisateur `biblio`[cite: 2].
2. Exécuter `sql/schema-postgres.sql` puis `sql/data.sql`[cite: 6, 7].

## Configuration
Copier `db.properties.example` vers `src/main/resources/db.properties` et renseigner `db.url`, `db.user` et `db.password`[cite: 2, 10].

## Compilation et lancement
`mvn clean package`[cite: 10]