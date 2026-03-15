pipeline {
    agent any
    stages {
        stage("Fetch") {
            steps {
                echo "Open the door, HAL."      
            }
        }
    }
}
