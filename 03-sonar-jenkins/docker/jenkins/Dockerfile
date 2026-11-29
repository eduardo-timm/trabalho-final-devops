# Imagem do Jenkins com Python e sonar-scanner
FROM jenkins/jenkins:lts-jdk17

USER root
RUN apt-get update \
 && apt-get install -y --no-install-recommends python3 unzip curl \
 && rm -rf /var/lib/apt/lists/*

# sonar-scanner para a analise do codigo
RUN curl -sSL -o /tmp/scanner.zip https://binaries.sonarsource.com/Distribution/sonar-scanner-cli/sonar-scanner-cli-6.2.1.4610-linux-x64.zip \
 && unzip -q /tmp/scanner.zip -d /opt \
 && ln -s /opt/sonar-scanner-6.2.1.4610-linux-x64/bin/sonar-scanner /usr/local/bin/sonar-scanner \
 && rm /tmp/scanner.zip

USER jenkins
# plugins usados no pipeline
RUN jenkins-plugin-cli --plugins workflow-aggregator git pipeline-stage-view pipeline-graph-view credentials-binding

# cria o usuario admin e a credencial do Sonar na primeira subida
COPY init.groovy.d/ /usr/share/jenkins/ref/init.groovy.d/
ENV JAVA_OPTS="-Djenkins.install.runSetupWizard=false"
