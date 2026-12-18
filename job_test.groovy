pipeline{
    agent{label 'slave1'}
    stages{
        stage("Test inicial"){
            steps{
                 sh "echo \"hola mundo\""
            }
        }
        stage("Esperar 15 segundos")
        {
            steps{
                script{
                    echo 'Esperando 15 segundos'
                    sleep(15)
                }
            }
        }
    }
}