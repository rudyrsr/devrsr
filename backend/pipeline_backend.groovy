def url_repo= "https://github.com/rudyrsr/academy-back.git"
pipeline{
    agent{label 'slave1'}
    tools{
         jdk 'java_v21'
         maven 'maven_v399'
    }
    stages{
        stage("Limpiar Espacio de trabajo"){
            steps{
                 cleanWs()
            }
        }
        stage("Descargar Proyecto")
        {
            steps{
                git credentialsId: 'cred_hub',branch:'develop', url:"${url_repo}"
            }
        }
        stage("Realizar build"){
            steps{
                  sh "mvn -v"
                  sh "pwd"
                  sh "mvn clean compile package"
            }

        }
        stage("Archivar artefacto"){
            steps{
                sh "mv am-core-web-service/target/am-core-web-service-1.0.0.jar am-core-web-service/target/app.jar"
                stash includes: 'am-core-web-service/target/app.jar', name:'backartifact'
                archiveArtifacts artifacts: 'am-core-web-service/target/app.jar', onlyIfSuccessful: true
            }
        }
        stage("Test con Grype"){
            agent { label 'agent_grype'}
            steps{
                 script{
                    unstash 'backartifact'
                    sh "/grype am-core-web-service/target/app.jar > Informe-scan-back.txt"
                    archiveArtifacts artifacts: 'Informe-scan-back.txt', onlyIfSuccessful: true
                 }
            }
 
        }
    }
}