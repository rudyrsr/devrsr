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
    }
}