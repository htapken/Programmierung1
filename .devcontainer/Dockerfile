FROM ghcr.io/quarto-dev/quarto:latest
# JDK 25 (LTS) aus dem offiziellen Temurin-Image
COPY --from=eclipse-temurin:25-jdk /opt/java/openjdk /opt/java/openjdk
ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="${JAVA_HOME}/bin:${PATH}"
