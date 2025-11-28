plugins {
    id("java-conventions")
    id("org.openjfx.javafxplugin")
    id("org.beryx.jlink")
}

group = project.group
version = project.version

dependencies {
    implementation(project(":kit"))
    implementation(project(":gluon-plugin"))
    implementation("jakarta.json:jakarta.json-api:2.1.3")
    runtimeOnly("org.eclipse.parsson:parsson:1.1.7")
}

base {
    archivesName = "scenebuilder"
}

val javafxVersion: String by project
javafx {
    version = javafxVersion
    modules("javafx.web", "javafx.fxml", "javafx.media", "javafx.swing")
}

application {
    mainModule = "com.gluonhq.scenebuilder.app" // name defined in module-info.java
    mainClass = "com.oracle.javafx.scenebuilder.app.SceneBuilderApp"
    //applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics", "--add-opens", "javafx.fxml/javafx.fxml=com.gluonhq.scenebuilder.kit", "-Djavafx.allowjs=true")
    applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics", "--add-opens", "javafx.fxml/javafx.fxml=ALL-UNNAMED", "--add-opens", "javafx.fxml/javafx.fxml=com.gluonhq.scenebuilder.kit", "-Djavafx.allowjs=true")
    applicationName = "SceneBuilder"
}

jlink {
    //addOptions("--bind-services", "--strip-debug", "--compress", "zip-6", "--no-header-files", "--no-man-pages")
    addOptions("--add-modules", "com.gluonhq.scenebuilder.kit,com.gluonhq.scenebuilder.gluon.plugin,com.gluonhq.scenebuilder.app,jakarta.json,org.eclipse.parsson", "--strip-debug", "--compress", "zip-6", "--no-header-files", "--no-man-pages")
    launcher {
        name = "SceneBuilder"
    }
    imageName = "scenebuilder-" + project.version
}

