// Projet DevOps - Oussema Mhamdi - 2SDE1
// Chaine complete : Git -> Maven -> SonarQube -> Docker -> Registre prive -> Deploiement (Spring + MySQL + Angular)
pipeline {
    agent any

    triggers {
        pollSCM('H/5 * * * *')     // Jenkins verifie le depot GitHub toutes les 5 minutes
    }

    environment {
        REGISTRY       = 'localhost:5001'
        IMAGE_BACKEND  = 'oussemamhamdi-2sde1-gestionprojets'
        IMAGE_FRONTEND = 'oussemamhamdi-2sde1-gestionprojets-frontend'
        TAG            = "${BUILD_NUMBER}"
    }

    stages {
        stage('Checkout Git') {
            steps { checkout scm }
        }

        stage('Maven : clean & compile') {
            steps { dir('backend') { sh 'mvn -B clean compile' } }
        }

        stage('Maven : tests') {
            steps { dir('backend') { sh 'mvn -B test' } }
            post { always { junit 'backend/target/surefire-reports/*.xml' } }
        }

        stage('Analyse SonarQube') {
            steps {
                // Analyse seule : le code n'est pas modifie selon les resultats
                withSonarQubeEnv(installationName: 'SonarQube', credentialsId: 'sonar-token-projet') {
                    dir('backend') {
                        sh '''mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -Dsonar.projectKey=2SDE1-mhamdi-projet \
                              -Dsonar.projectName="Projet DevOps - Oussema Mhamdi 2SDE1"'''
                    }
                }
            }
        }

        stage('Quality Gate (informatif)') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    script {
                        def qg = waitForQualityGate abortPipeline: false
                        echo "Statut du Quality Gate SonarQube : ${qg.status}"
                    }
                }
            }
        }

        stage('Maven : package & install') {
            steps {
                dir('backend') { sh 'mvn -B install -DskipTests' }
                archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            }
        }

        stage('Docker : build des images') {
            steps {
                sh 'docker build -t $REGISTRY/$IMAGE_BACKEND:$TAG -t $REGISTRY/$IMAGE_BACKEND:latest backend'
                sh 'docker build -t $REGISTRY/$IMAGE_FRONTEND:$TAG -t $REGISTRY/$IMAGE_FRONTEND:latest frontend'
            }
        }

        stage('Docker : push vers le registre prive') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'registry-prive',
                                 usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS')]) {
                    sh '''
                      echo "$REG_PASS" | docker login $REGISTRY -u "$REG_USER" --password-stdin
                      for img in $IMAGE_BACKEND $IMAGE_FRONTEND; do
                        docker push $REGISTRY/$img:$TAG
                        docker push $REGISTRY/$img:latest
                      done
                      docker logout $REGISTRY
                    '''
                }
            }
        }

        stage('Deploiement Docker Compose') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'registry-prive',
                                 usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS')]) {
                    sh '''
                      echo "$REG_PASS" | docker login $REGISTRY -u "$REG_USER" --password-stdin
                      docker compose pull backend frontend
                      docker compose up -d
                      docker logout $REGISTRY
                    '''
                }
            }
        }

        stage('Verification') {
            steps {
                sh '''
                  for i in $(seq 1 40); do
                    curl -sf http://localhost:8089/entreprise/all && break
                    sleep 3
                  done
                '''
                sh 'curl -sf -o /dev/null -w "frontend HTTP %{http_code}\\n" http://localhost:4200/'
                sh 'docker compose ps'
                sh 'docker logs projet-backend 2>&1 | grep "Started BackendApplication"'
            }
        }
    }

    post {
        success { echo "Projet livre : image $IMAGE_BACKEND:$TAG deployee." }
        failure { sh 'docker compose logs --tail=50 || true' }
    }
}
