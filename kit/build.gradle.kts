plugins {
    id("java-conventions")
}

group = project.group
version = project.version

dependencies {
    implementation("jakarta.json:jakarta.json-api:2.1.3")
    runtimeOnly("org.eclipse.parsson:parsson:1.1.7")
    implementation("org.apache.maven.resolver:maven-resolver-supplier:2.0.0-alpha-8")
    testImplementation("org.assertj:assertj-core:3.27.6")
}
val javafxVersion: String by project
javafx {
    version = javafxVersion
    modules("javafx.graphics", "javafx.controls", "javafx.fxml", "javafx.swing", "javafx.media", "javafx.web")
}

modularity.patchModule("org.apache.maven.model.merge", "maven-model-builder-4.0.0-alpha-12.jar")

