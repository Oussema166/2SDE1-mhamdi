pipeline {
    agent any

    environment {
        REGISTRY = 'localhost:5000'          // registre Docker prive local
        BACKEND_IMAGE  = 'backend-app'
        FRONTEND_IMAGE = 'frontend-app'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Tests Backend (Maven)') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean package'
                }
            }
            post {
                always { junit 'backend/target/surefire-reports/*.xml' }
            }
        }

        stage('Build images Docker') {
            steps {
                sh 'docker compose build'
                sh 'docker images | grep -E "backend-app|frontend-app"'
            }
        }

        stage('Push images vers le registre') {
            steps {
                sh '''
                  for img in $BACKEND_IMAGE $FRONTEND_IMAGE; do
                    docker tag $img:latest $REGISTRY/$img:latest
                    docker tag $img:latest $REGISTRY/$img:$BUILD_NUMBER
                    docker push $REGISTRY/$img:latest
                    docker push $REGISTRY/$img:$BUILD_NUMBER
                  done
                  curl -s http://$REGISTRY/v2/_catalog
                '''
            }
        }

        stage('Deploiement Docker Compose') {
            steps {
                sh 'docker compose up -d'
                sh 'sleep 40 && docker compose ps'
                sh 'curl -sf http://localhost:8089/entreprise/all'
            }
        }
    }

    post {
        success { echo 'Pipeline termine avec succes : application deployee.' }
        failure { echo 'Echec du pipeline.' }
    }
}
