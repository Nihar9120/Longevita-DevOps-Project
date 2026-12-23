@Library('Shared') _
pipeline {
    agent {
        label 'preeti'
    }
    stages {
        stage('Git: Code Checkout') {
            steps {
                script {
                    code_checkout("","main")
                }
            }
        }
        stage('Trivy: FileSystem Scan') {
            steps {
                script {
                    trivy_scan()
                }
            }
        }
        stage('OWASP: Dependency Check') {
            steps {
                script {
                    
                }
            }
        }
        stage('SonarQube: Code Analysis') {
            steps {
                script {
                    sonarqube_analysis("Sonar","longevita","longevita")
                }
            }
        }
        stage('SonarQube: Code Quality Gate') {
            steps {
                script {
                    sonarqube_code_quality()
                }
            }
        }
    }
}