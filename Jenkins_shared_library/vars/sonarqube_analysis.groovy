
def call(String SonarQubeAPI, String ProjectName, String ProjectKey) {

    def sonar_Home = tool 'Sonar'

    withSonarQubeEnv(${SonarQubeAPI}) {
        sh """
        ${sonar_Home}/bin/sonar-scanner \
        -Dsonar.projectName=${ProjectName} \
        -Dsonar.projectKey=${ProjectKey} \
        -X 
        """
    }
}