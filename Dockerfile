# Étape 1 : Build avec Maven
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Définir le répertoire de travail
WORKDIR /app

# Copier le pom.xml et les sources
COPY pom.xml .
COPY src ./src

# Construire l'application (génère le WAR)
RUN mvn clean package -DskipTests

# Étape 2 : Déployer sur Tomcat
FROM tomcat:10.1.55-jdk17

# Supprimer les applications par défaut de Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Copier le WAR généré depuis l'étape précédente
COPY --from=build /app/target/gestion_spring_mvc.war /usr/local/tomcat/webapps/ROOT.war

# Exposer le port 8080 (port par défaut de Tomcat dans le conteneur)
EXPOSE 8080

# Démarrer Tomcat
CMD ["catalina.sh", "run"]