def call(String imageName, String credId) {

    stage('Docker Build') {
        sh "docker build -t ${imageName} ."
    }

    stage('Docker Login') {
        withCredentials([usernamePassword(
            credentialsId: credId,
            usernameVariable: 'USER',
            passwordVariable: 'PASS'
        )]) {
            sh "docker login -u ${USER} -p ${PASS}"
        }
    }

    stage('Docker Push') {
        sh "docker push ${imageName}"
    }
}
