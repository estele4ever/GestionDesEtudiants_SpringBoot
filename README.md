

## Comment Exécuter le Projet

### Prérequis
- Java 17 ou supérieur
- Maven (inclus via `./mvnw`)

### Étapes de lancement

1.  **Configuration de la base de données** : 
    Le projet utilise MySQL par défaut. Assurez-vous d'avoir une base de données configurée ou de modifier le fichier `src/main/resources/application.properties` (ou `.env`) si nécessaire. *Note: Une base de données H2 peut être configurée pour un test rapide sans installation MySQL.*

2.  **Compilation** :
    ```bash
    ./mvnw clean compile
    ```

3.  **Lancement** :
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **Accès** :
    Ouvrez votre navigateur sur [http://localhost:8082](http://localhost:8080).


