pipeline {
    agent any

    options {
        timestamps()
        skipDefaultCheckout(true)
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build - Docker') {
            steps {
                echo 'Compilando o projeto no container Docker...'
                sh 'docker compose -f docker/docker-compose.build.yml run --rm build'
            }
        }

        stage('Test - Docker') {
            steps {
                echo 'Executando os testes no container Docker...'
                sh 'docker compose -f docker/docker-compose.test.yml run --rm test'
            }
        }
    }

    post {
        always {
            echo 'Pipeline finalizado.'
        }
    }
}
