tasks.register("printProjectInfo") {
    group = "info"
    doLast {
        println("Nama project: ${project.name}")
        println("Group: ${project.group}")
        println("Versi: ${project.version}")
    }
}