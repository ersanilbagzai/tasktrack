pipeline {
    agent any

    stages {
        stage('Build and test') {
            steps {
                dir('tasktrack-parent') {
                    sh './mvnw -B --no-transfer-progress -Pci clean verify'
                }
            }
        }
    }

    post {
        always {
            junit '**/target/surefire-reports/TEST-*.xml, **/target/failsafe-reports/TEST-*.xml'
        }
    }
}
