pipeline {
    agent any

    triggers {
        // Verifie le depot toutes les 5 minutes (Jenkins en local)
        pollSCM('H/5 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Sakina-msa/simulateur-course-automobile.git'
            }
        }
        stage('Build') {
            steps {
                sh 'mkdir -p bin && javac -d bin src/*.java tests/*.java'
            }
        }
        stage('Test') {
            steps {
                sh 'java -cp bin TestsCourse'
            }
        }
        stage('Docker build') {
            steps {
                sh 'docker build -t course-automobile .'
            }
        }
        stage('Deploy') {
            steps {
                sh 'docker rm -f course-automobile-run || true'
                sh 'docker run --name course-automobile-run course-automobile'
            }
        }
    }
}
