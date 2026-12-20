pipeline {
    agent any
    tools { maven 'Maven3' }
    options {
        skipDefaultCheckout(true)
        timeout(time: 20, unit: 'MINUTES')
    }
    environment {
        SONAR_HOST_URL = 'http://127.0.0.1:19000'
        SONAR_PROJECT = 'SonarQubePipeLine-ElOuahabiKarim'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Compilation et tests') {
            steps {
                script {
                    if (isUnix()) { sh 'mvn -B -ntp clean verify' }
                    else { bat 'mvn -B -ntp clean verify' }
                }
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
            post { always { junit 'target/surefire-reports/*.xml' } }
        }
        stage('SAST SonarQube') {
            steps {
                withCredentials([string(credentialsId: 'sonar-tp-token', variable: 'SONAR_TOKEN')]) {
                    script {
                        def scan = "mvn -B -ntp org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.projectKey=${env.SONAR_PROJECT} -Dsonar.projectName=${env.SONAR_PROJECT} -Dsonar.qualitygate.wait=true -Dsonar.qualitygate.timeout=300"
                        if (isUnix()) { sh scan } else { bat scan }
                    }
                }
            }
        }
    }
}
