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
                git credentialsId: 'cred_hub',branch:'develop', url:'https://github.com/rudyrsr/academy-back.git'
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