pipeline {
  agent any

  environment {
    IMAGE_NAME = "eishajunaid/jenkins-lab"
    DOCKERHUB  = credentials('dockerhub-creds')
  }

  triggers {
    pollSCM('H/2 * * * *')
  }

  stages {

    stage('Checkout') {
      steps { checkout scm }
    }

    stage('Unit Tests') {
      steps {
        sh 'mvn -B test'
      }
      post {
        always {
          junit 'target/surefire-reports/*.xml'
        }
      }
    }

    stage('Build Image') {
      steps {
        sh 'docker build -t $IMAGE_NAME:$BUILD_NUMBER -t $IMAGE_NAME:latest .'
      }
    }

    stage('Push to Docker Hub') {
      steps {
        sh 'echo $DOCKERHUB_PSW | docker login -u $DOCKERHUB_USR --password-stdin'
        sh 'docker push $IMAGE_NAME:$BUILD_NUMBER'
        sh 'docker push $IMAGE_NAME:latest'
      }
    }

    stage('Deploy') {
      steps {
        sh '''
          docker rm -f hw-app || true
          docker run -d --name hw-app -p 8000:8000 $IMAGE_NAME:latest
        '''
      }
    }
  }

  post {
    always  { sh 'docker logout || true' }
    success { echo 'Pipeline succeeded: app deployed.' }
    failure { echo 'Pipeline failed: check the failed stage.' }
  }
}