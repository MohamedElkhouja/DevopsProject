pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    options {
        disableConcurrentBuilds()
    }

    environment {
        REGISTRY       = 'localhost:5000'
        IMAGE          = 'backend-app:latest'
        REGISTRY_IMAGE = "${REGISTRY}/backend-app:latest"
        NETWORK        = 'app-network'
        DB_NAME        = 'appdb'
        APP_PORT       = '8081'
    }

    stages {
        stage('Git') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test Maven') {
            steps {
                sh 'mvn -B clean verify'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t "$IMAGE" .'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'docker-registry-credentials',
                        usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS')]) {
                    sh '''
                        echo "$REG_PASS" | docker login "$REGISTRY" -u "$REG_USER" --password-stdin
                        docker tag "$IMAGE" "$REGISTRY_IMAGE"
                        docker push "$REGISTRY_IMAGE"
                    '''
                }
            }
        }

        stage('Deploiement MySQL') {
            steps {
                withCredentials([string(credentialsId: 'mysql-root-password',
                        variable: 'MYSQL_ROOT_PASSWORD')]) {
                    sh '''
                        docker network inspect "$NETWORK" >/dev/null 2>&1 || docker network create "$NETWORK"

                        if docker container inspect mysql >/dev/null 2>&1; then
                            docker start mysql
                            docker network connect "$NETWORK" mysql 2>/dev/null || true
                        else
                            docker run -d --name mysql \
                                --network "$NETWORK" \
                                --restart unless-stopped \
                                -e MYSQL_ROOT_PASSWORD \
                                -e MYSQL_DATABASE="$DB_NAME" \
                                -v mysql-data:/var/lib/mysql \
                                mysql:8.4
                        fi
                    '''
                }
                timeout(time: 3, unit: 'MINUTES') {
                    sh '''
                        until docker exec mysql sh -c 'MYSQL_PWD="$MYSQL_ROOT_PASSWORD" mysql -h 127.0.0.1 -uroot -e "SELECT 1"' >/dev/null 2>&1
                        do
                            echo "Attente de MySQL..."
                            sleep 5
                        done
                        echo "MySQL est pret"
                    '''
                }
            }
        }

        stage('Deploiement backend-app') {
            steps {
                withCredentials([
                    usernamePassword(credentialsId: 'docker-registry-credentials',
                        usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS'),
                    string(credentialsId: 'mysql-root-password',
                        variable: 'SPRING_DATASOURCE_PASSWORD')
                ]) {
                    sh '''
                        if docker container inspect backend-app >/dev/null 2>&1; then
                            docker stop backend-app
                            docker rm backend-app
                        fi

                        echo "$REG_PASS" | docker login "$REGISTRY" -u "$REG_USER" --password-stdin
                        docker pull "$REGISTRY_IMAGE"

                        docker run -d --name backend-app \
                            --network "$NETWORK" \
                            -p "$APP_PORT":8080 \
                            -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/$DB_NAME?useSSL=false&allowPublicKeyRetrieval=true" \
                            -e SPRING_DATASOURCE_USERNAME=root \
                            -e SPRING_DATASOURCE_PASSWORD \
                            "$REGISTRY_IMAGE"
                    '''
                }
            }
        }

        stage('Verification') {
            steps {
                timeout(time: 3, unit: 'MINUTES') {
                    sh '''
                        until docker logs backend-app 2>&1 | grep -E "Started .+ in [0-9.]+ seconds"
                        do
                            if [ "$(docker inspect -f '{{.State.Running}}' backend-app)" != "true" ]; then
                                echo "Le conteneur backend-app s'est arrete"
                                exit 1
                            fi
                            sleep 5
                        done
                    '''
                }
                sh 'docker ps'
                sh 'docker logs backend-app'
            }
        }
    }

    post {
        success {
            echo 'Deploiement reussi'
        }
        failure {
            sh 'docker ps -a || true'
            sh 'docker logs --tail 100 backend-app || true'
        }
        always {
            sh 'docker logout "$REGISTRY" || true'
        }
    }
}
EO

cat > src/main/java/com/example/backend/BackendApplication.java <<'EOF'
package com.example.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }
}
