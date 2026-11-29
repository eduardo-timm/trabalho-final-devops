// Pipeline do trabalho final - Eduardo Timm Mendes
// O Jenkins baixa este repositorio do GitHub e roda as etapas abaixo
pipeline {
    agent any

    environment {
        SONAR_HOST = 'http://sonarqube:9000'   // nome do container na rede do Docker
    }

    stages {
        stage('Codigo') {
            steps {
                echo 'Codigo baixado do GitHub'
                sh 'git log -1 --oneline'
            }
        }

        stage('Build') {
            steps {
                echo 'Verificando se o codigo Python compila'
                sh 'python3 -m py_compile app/notas.py'
            }
        }

        stage('Testes') {
            steps {
                echo 'Rodando os testes automatizados'
                sh 'cd app && python3 -m unittest -v'
            }
        }

        stage('Analise SonarQube') {
            steps {
                // o token fica guardado no Jenkins, nao aparece no codigo
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh 'cd app && sonar-scanner -Dsonar.host.url=$SONAR_HOST -Dsonar.token=$SONAR_TOKEN'
                }
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploy simulado: copiando a aplicacao para a pasta de publicacao'
                sh 'mkdir -p /var/jenkins_home/deploy && cp app/notas.py /var/jenkins_home/deploy/'
                sh 'ls -l /var/jenkins_home/deploy'
            }
        }
    }

    post {
        success { echo 'Pipeline finalizado com sucesso!' }
        failure { echo 'Pipeline falhou, verificar os logs.' }
    }
}
