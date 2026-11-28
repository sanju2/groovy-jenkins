def build(String environment, String application, String version) {

    echo "Starting deployment..."
    echo "Application : ${application}"
    echo "Version     : ${version}"
    echo "Environment : ${environment}"

    if (environment == "build") {
        echo "build deployment detected."
    } else {
        echo "wrong deployment."
    }

    echo "Build ${application}:${version} to ${environment}..."

    sh """
        echo "Running build command..."
        echo "kubectl apply -f build.yaml"
    """

    echo "Build completed successfully!"
}

return this