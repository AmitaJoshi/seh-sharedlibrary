def call(){
    pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                script {
                    echo 'Building the project...'
                    // Add your build commands here
                }
            }
        }
        stage('Static Code Analysis') {
            steps {
                script {
                    echo 'Static code analysis.'
                    // Add your test commands here
                }
            }
        }
        stage('build docker image and push to artifactory') {
            steps {
                script {
                    echo 'Building docker image and pushing to artifactory...'
                }
            }
        }
    }
}
}