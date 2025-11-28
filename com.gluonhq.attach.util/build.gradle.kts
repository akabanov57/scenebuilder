plugins {
    id("java-conventions")
}

group = "com.gluonhq.attach"
version = "4.0.25-SNAPSHOT"

val javafxVersion: String by project
javafx {
    version = javafxVersion
    modules("javafx.graphics")
}
