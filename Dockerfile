FROM maven:3.6.3-jdk-11 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src src
RUN mvn -B -q package

FROM ubuntu:20.04
ENV DEBIAN_FRONTEND=noninteractive LANG=C.UTF-8

# Java + un bureau virtuel (Xvfb, Openbox) affiché dans le navigateur par noVNC.
RUN apt-get update && apt-get install -y --no-install-recommends \
        openjdk-11-jre \
        xvfb openbox xcompmgr tint2 x11vnc novnc websockify \
        libgtk-3-0 libxtst6 libxxf86vm1 libgl1 fonts-dejavu-core \
    && ln -sf vnc.html /usr/share/novnc/index.html \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY --from=build /build/target/gestion-scolarite.jar app.jar
COPY docker/entrypoint.sh /entrypoint.sh
COPY docker/tint2rc /etc/tint2rc

EXPOSE 6080 5900
ENTRYPOINT ["/entrypoint.sh"]
