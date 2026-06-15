plugins {
    application
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":kobf-core"))
    implementation(libs.clikt)
    testImplementation(libs.junit.jupiter)
}

application {
    mainClass.set("io.kobf.cli.MainKt")
}
