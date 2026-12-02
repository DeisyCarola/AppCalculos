pipeline{
    agent any
    tools{
        maven 'Maven3'
    }
    triggers{
        githubPush()
    }
    environment{
        POM="pom.xml"
    }
    stages{
        stage('Descarga'){
            steps{
                git url:'https://github.com/DeisyCarola/AppCalculos.git', branch:'main'
            }
        }
        stage('Compilacion'){
            steps{
                bat 'mvn -f %POM% -B package'
            }
        }
        stage('Prueba'){
            steps{
                bat 'mvn -f %POM% test'
            }
            post{
                always{
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Empaquetado'){
            steps{
                archiveArtifacts artifacts: 'target/*.jar', fingerprint:true
            }
        }
    }
}
