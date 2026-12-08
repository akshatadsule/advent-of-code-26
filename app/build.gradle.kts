import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    application
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(27)
    }
}

application {
    mainClass = "com.adsule.aoc.AdventOfCode"
}

testing {
    suites {
        named<JvmTestSuite>("test") {
            useJUnitJupiter(libs.versions.junit)
        }
    }
}

tasks.named<JavaExec>("run") {
    // Run from the repo root so the app can find inputs/
    workingDir = rootDir
}

tasks.withType<Test>().configureEach {
    testLogging {
        // Show each test's result, along with any debug printing done by the solution
        events("passed", "skipped", "failed")
        exceptionFormat = TestExceptionFormat.FULL
        showStandardStreams = true
    }
}
