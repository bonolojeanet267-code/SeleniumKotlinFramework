pipeline {
    agent any

    tools {
        maven 'Maven-3.9.14'
        jdk 'JDK-17'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox'], description: 'Browser to run UI tests against')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run browser tests headless')
    }

    environment {
        MAVEN_OPTS = '-Dmaven.repo.local=.m2/repository'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn -B clean compile test-compile'
            }
        }

        stage('Run Tests') {
            steps {
                bat "mvn -B test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
            }
        }
    }

    post {
        always {
            // JUnit-format results from Maven Surefire (LoginTest, CartTest, CheckoutTest, PostApiTests)
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true

            // ExtentReports HTML report
            publishHTML(target: [
                allowMissing: true,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'target/extent-reports',
                reportFiles: '*.html',
                reportName: 'SauceDemo Extent Report'
            ])

            // Screenshots captured on failure
            archiveArtifacts artifacts: 'target/extent-reports/screenshots/*.png', allowEmptyArchive: true
        }
        success {
            echo 'Build and tests passed.'
        }
        failure {
            echo 'Build or tests failed — check the Extent report and screenshots above.'
        }
    }
}