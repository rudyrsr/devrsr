def url_repo= "https://github.com/rudyrsr/academy-front.git"
pipeline{
    agent{label 'node_deploy'}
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
                  sh "docker run --rm -v \$(pwd):/usr/src/app -w /usr/src/app node:20.11 sh -c 'npm install && npm run build'"
                  sh 'pwd'
            }

        }
    }
}