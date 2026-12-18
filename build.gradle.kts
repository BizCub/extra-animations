multiloader {
    setMREnvironment(mrEnvs.clientOnly)
    setCFEnvironment(cfEnvs.client)

    configureLoaders {
        addDependency(
            dependency = "maven.modrinth:player-animation-library:${getDep("player-animation-library")}",
            isPublishDepEnabled = true,
            isPublishDepRequired = true
        )

        if (isFabric) {
            addDependency(
                dependency = getFabricApiDep(),
                isPublishDepEnabled = true,
                isPublishDepRequired = true
            )
        }
    }
}
