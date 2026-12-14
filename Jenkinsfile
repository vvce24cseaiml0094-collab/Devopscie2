pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    environment {
        SONAR_USER_HOME = 'C:\\sonar-cache'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    withCredentials([string(
                        credentialsId: 'sonarqube-token',
                        variable: 'SONAR_TOKEN'
                    )]) {
                        bat 'mvn sonar:sonar -Dsonar.token=%SONAR_TOKEN%'
                    }
                }
            }
        }
    }
}
