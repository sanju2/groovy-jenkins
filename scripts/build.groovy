def build(String environment, String application, String version) {

    echo "Starting deployment..."
    echo "Application : ${application}"
    echo "Version     : ${version}"
    echo "Environment : ${environment}"

    if (environment == "prod") {
        echo "Dev deployment detected."
    } else {
        echo "Production deployment."
    }

    echo "Deploying ${application}:${version} to ${environment}..."

    sh """
        echo "Running dev command..."
        echo "kubectl apply -f dev.yaml"
    """

    echo "Dev Deployment completed successfully!"
}

return this