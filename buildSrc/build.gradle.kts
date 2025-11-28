plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
}

dependencies {
    implementation("org.javamodularity.moduleplugin:org.javamodularity.moduleplugin.gradle.plugin:2.0.0")
    implementation("org.openjfx.javafxplugin:org.openjfx.javafxplugin.gradle.plugin:0.1.0")
    implementation("org.beryx.jlink:org.beryx.jlink.gradle.plugin:3.1.4-rc")
}
