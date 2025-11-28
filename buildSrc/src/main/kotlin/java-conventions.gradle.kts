import org.gradle.kotlin.dsl.configure
import org.javamodularity.moduleplugin.extensions.TestModuleOptions

plugins {
    id("java")
    id("org.openjfx.javafxplugin")
    id("org.javamodularity.moduleplugin")
    id("maven-publish")
}

repositories {
    mavenCentral()
    mavenLocal()
    maven {
        url = uri("https://nexus.gluonhq.com/nexus/content/repositories/releases/")
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.14.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    sourceCompatibility = JavaVersion.toVersion("25")
    targetCompatibility = JavaVersion.toVersion("25")
    modularity.inferModulePath = false
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
        }
        // Add your repository
    }
}

//tasks.compileJava {
//    options.isDebug = true
//}

tasks {
    test {
        extensions.configure(TestModuleOptions::class) {
            runOnClasspath = true
        }
        useJUnitPlatform()
        testLogging {
            events("passed")
        }
        jvmArgs("-Djavafx.allowjs=true", "--enable-native-access=ALL-UNNAMED")
    }
}
