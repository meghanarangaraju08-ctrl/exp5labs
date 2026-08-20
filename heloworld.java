pipeline {
agent any
stages{
stage('compile'){
steps{
sh'javac helloworld.java'
}
}
stage('run'){
steps{
sh'java.helloworld'
}
}
}
}
