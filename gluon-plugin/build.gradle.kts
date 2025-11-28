plugins {
    id("java-conventions")
}

group = project.group
version = project.version

dependencies {
    implementation(project(":kit"))
    implementation(project(":com.gluonhq.attach.display"))
    implementation("com.gluonhq:charm-glisten:6.2.3")
}

val javafxVersion: String by project
javafx {
    version = javafxVersion
    modules("javafx.graphics", "javafx.controls", "javafx.fxml", "javafx.web")
}

