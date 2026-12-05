pipeline {
    agent any
    tools { maven 'Maven3' }
    options { skipDefaultCheckout(true) }
    triggers { githubPush() }
    stages {
        stage('Checkout') { steps { checkout scm } }
        stage('Compile') { steps { sh 'mvn -B clean compile' } }
        stage('Test') { steps { sh 'mvn -B test' } }
        stage('Package') { steps { sh 'mvn -B -DskipTests package' } }
    }
    post {
        always { junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true }
        success { archiveArtifacts artifacts: 'target/*.jar', fingerprint: true }
    }
}
