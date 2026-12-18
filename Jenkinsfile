pipeline {
    agent any

    options {
        timestamps()
    }

    environment {
        DB_ENABLED = 'true'
        DB_URL = 'jdbc:mysql://localhost:3306/doctor_appointment_db'
        DB_USERNAME = 'root'
        DB_PASSWORD = credentials('doctor-db-password')
    }

    stages {

        // Stage 1: Get source code from GitHub
        stage('Checkout Code') {
            steps {
                echo 'Checking out Doctor Appointment QA project from GitHub'

                git branch: 'main',
                    url: 'https://github.com/priyanka-behera983/doctor-appointment-qa.git'
            }
        }

        // Stage 2: Verify Java and Maven
        stage('Verify Java and Maven') {
            steps {
                echo 'Checking Java version'
                bat 'java -version'

                echo 'Checking Maven version'
                bat 'mvn -version'
            }
        }

        // Stage 3: Build and execute tests
        stage('Build and Test') {
            steps {
                echo 'Starting Doctor Appointment QA tests'

                bat 'mvn clean test'
            }
        }
    }

    post {

        // Archive test reports after execution
        always {
            archiveArtifacts(
                artifacts: 'target/surefire-reports/**/*',
                allowEmptyArchive: true
            )
        }

        // Successful execution
        success {
            echo 'SUCCESS: Doctor Appointment QA tests passed!'
        }

        // Failed execution
        failure {
            echo 'FAILURE: Doctor Appointment QA pipeline failed.'
            echo 'Please check the Jenkins Console Output.'
        }
    }
}
