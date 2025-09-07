pipeline {
    agent any
    
    tools {
        maven 'Maven-3.9.0' // Configure Maven version in Jenkins Global Tool Configuration
        jdk 'JDK-11' // Configure JDK version in Jenkins Global Tool Configuration
    }
    
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        
        stage('Clean') {
            steps {
                bat 'mvn clean'
            }
        }
        
        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
        
        stage('Generate Allure Report') {
            steps {
                bat 'mvn allure:report'
            }
        }
        
        stage('Collect Reports') {
            steps {
                script {
                    // Create jenkins-reports directory and copy all reports
                    bat '''
                        if not exist "target\\jenkins-reports" mkdir "target\\jenkins-reports"
                        
                        if exist "test-reports" (
                            xcopy "test-reports\\*" "target\\jenkins-reports\\extent-reports\\" /E /I /Y
                        )
                        
                        if exist "target\\allure-results" (
                            xcopy "target\\allure-results\\*" "target\\jenkins-reports\\allure-results\\" /E /I /Y
                        )
                        
                        if exist "target\\site\\allure-maven-plugin" (
                            xcopy "target\\site\\allure-maven-plugin\\*" "target\\jenkins-reports\\allure-report\\" /E /I /Y
                        )
                        
                        if exist "target\\surefire-reports" (
                            xcopy "target\\surefire-reports\\*" "target\\jenkins-reports\\surefire-reports\\" /E /I /Y
                        )
                    '''
                }
            }
        }
    }
    
    post {
        always {
            // Publish TestNG results
            publishTestResults testResultsPattern: 'target/jenkins-reports/surefire-reports/TEST-*.xml'
            
            // Publish Allure results
            allure([
                includeProperties: false,
                jdk: '',
                properties: [],
                reportBuildPolicy: 'ALWAYS',
                results: [[path: 'target/jenkins-reports/allure-results']]
            ])
            
            // Archive all reports
            archiveArtifacts artifacts: 'target/jenkins-reports/**/*', fingerprint: true
            
            // Publish HTML reports (Extent Reports)
            publishHTML([
                allowMissing: false,
                alwaysLinkToLastBuild: true,
                keepAll: true,
                reportDir: 'target/jenkins-reports/extent-reports',
                reportFiles: '*.html',
                reportName: 'Extent Report'
            ])
        }
        
        success {
            echo 'Tests passed! All reports generated successfully.'
        }
        
        failure {
            echo 'Tests failed! Check the reports for details.'
        }
    }
}
