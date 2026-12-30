pipeline {
    agent any

    environment {
        CI = "true"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Smoke Tests') {
            steps {
                sh 'export PATH=/opt/homebrew/bin:/usr/local/bin:$PATH && mvn -B test -DsuiteXmlFile=smoke.xml'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/TEST-*.xml'
            archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}