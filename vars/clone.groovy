def call(String url = "https://github.com/Shaik282/Django-Todo.git", String branch = "main") {
    pipeline {
        agent any

        stages {
            stage('Clone Repository') {
                steps {
                    git branch: branch, url: url
                }
            }

            stage('Setup Virtualenv') {
                steps {
                    sh '''
                        python3 -m venv venv
                        . venv/bin/activate
                        pip install --upgrade pip
                        pip install -r requirements.txt
                    '''
                }
            }

            stage('Run Django Server') {
                steps {
                    sh '''
                        . venv/bin/activate
                        python3 manage.py runserver 0.0.0.0:8000
                    '''
                }
            }
        }
    }
}
