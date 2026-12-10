multiloader {
    setMREnvironment(mrEnvs.clientOnly)
    setCFEnvironment(cfEnvs.client)

    configureLoaders {
        addDependency(
            dependency = "maven.modrinth:player-animation-library:${getDep("player-animation-library")}",
            isPublishDepEnabled = true,
            isPublishDepRequired = true,
            publishProjectId = "player-animation-library"
        )

        if (isFabric) {
            addDependency(
                dependency = "net.fabricmc.fabric-api:fabric-api:${getDep("fabric-api")}",
                isPublishDepEnabled = true,
                isPublishDepRequired = true
            )
        }
    }
}
