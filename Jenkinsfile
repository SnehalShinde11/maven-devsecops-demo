
pipeline {

    // Run the pipeline on any available Jenkins agent.
    agent any

    options {

        // Add timestamps to every console log line for easier troubleshooting.
        timestamps()

        // Prevent multiple builds of this same job from running simultaneously.
        // This avoids conflicts when builds share a workspace.
        disableConcurrentBuilds()

        // Stop the pipeline if it exceeds 20 minutes.
        // Prevents builds from hanging indefinitely.
        timeout(time: 20, unit: 'MINUTES')

        // Disable Jenkins' automatic source checkout.
        // We perform an explicit checkout in the Checkout stage.
        skipDefaultCheckout(true)
    }

    stages {

        stage('Checkout') {
            steps {

                // Display a message in the Jenkins console.
                echo 'Checking out source code from GitHub'

                // Checkout the repository and branch configured in the Jenkins job.
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {

                // Execute Maven's clean and verify lifecycle.
                // clean: removes previous build output.
                // verify: compiles, runs unit tests, creates the JAR,
                // generates JaCoCo reports and checks the coverage threshold.
                sh 'mvn -B -ntp clean verify'
            }
        }
    }

    post {

        // Execute these actions regardless of pipeline success or failure.
        always {

            echo 'Publishing test results and build reports'

            // Publish JUnit test results in the Jenkins UI.
            // Jenkins can display passed, failed and skipped test details.
            junit(
                testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true
            )

            // Archive generated JAR files and JaCoCo reports.
            // fingerprint: true enables artifact tracking across Jenkins builds.
            archiveArtifacts(
                artifacts: 'target/*.jar,target/site/jacoco/**',
                allowEmptyArchive: true,
                fingerprint: true
            )
        }

        // Execute this block only when the pipeline succeeds.
        success {
            echo 'CI pipeline completed successfully'
        }

        // Execute this block only when the pipeline fails.
        failure {
            echo 'CI pipeline failed. Check the console output.'
        }
    }
}
