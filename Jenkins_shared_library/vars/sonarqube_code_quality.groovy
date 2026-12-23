
def call() {
    timeout(time: 5, unit: "MINUTES")
    withForQualityGate abortPipeline: true
} 