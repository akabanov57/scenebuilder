plugins {
    id("java-conventions")
}

group = "com.gluonhq.attach"
version = "4.0.25-SNAPSHOT"

dependencies {
    implementation(project(":com.gluonhq.attach.util"))
    implementation(project(":com.gluonhq.attach.lifecycle"))
}

val javafxVersion: String by project
javafx {
    version = javafxVersion
    modules("javafx.graphics")
}
