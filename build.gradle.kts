plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    // Драйвер бази даних H2
    implementation("com.h2database:h2:2.2.224")

    // Додаємо Flyway для міграцій
    implementation("org.flywaydb:flyway-core:9.22.3")
}

tasks.test {
    useJUnitPlatform()
}