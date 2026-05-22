plugins {
    checkstyle
}

checkstyle {
    toolVersion = "13.4.2"
    configFile = file("${rootProject.projectDir}/checkstyle.xml")

    isShowViolations = true
    isIgnoreFailures = true
}
