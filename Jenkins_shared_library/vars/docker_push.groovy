
def call(String DockerHubUser, String ProjectName, String ImageTag) {
    withCredentials([usernamePassword(credentialsId: 'docker', PasswordVariable: 'dockerHubPass', UsernameValue: 'dockerHubUser')]) {
        sh "docker login -u ${dockerHubUser} -p ${dockerHubPass}"
    }
    sh "docker push ${DockerHubUser}/${ProjectName}:${ImageTag}"
}