pipeline {
    agent any

    tools {
        maven 'Maven_3.9.12'   // Jenkins me configured Maven tool ka naam
        jdk 'Java_25'          // Jenkins me configured JDK tool ka naam
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/dubey12163/OrangeHrm.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install -DskipTests=false'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Publish Reports') {
            steps {
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'Extent Report'
                ])

                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/cucumber-report',
                    reportFiles: 'report1.html',
                    reportName: 'Cucumber Report'
                ])
            }
        }

   // stage('Deploy to Tomcat') {
   // steps {
     //   bat '''
     //'   copy target\\Orangehrm-0.0.1-SNAPSHOT.war C:\\ProgramData\\Apache\\Tomcat\\webapps\\Orangehrm.war
        '''
   // }
//}

        }

        stage('Docker Build & Push') {
            steps {
                bat '''
                docker build -t myorg/orangehrm:latest .
                docker push myorg/orangehrm:latest
                '''
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'target/*.jar, target/*.war', fingerprint: true
        }
        success {
            echo 'Build, Test, and Deployment completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Please check logs.'
        }
    }
}
