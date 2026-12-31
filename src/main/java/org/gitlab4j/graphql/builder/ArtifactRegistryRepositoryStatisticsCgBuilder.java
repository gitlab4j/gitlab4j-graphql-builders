package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Read-time statistics for a hosted repository in Artifact Registry.
 */
public class ArtifactRegistryRepositoryStatisticsCgBuilder extends CgTypeBuilder<ArtifactRegistryRepositoryStatisticsCgBuilder> {

    public ArtifactRegistryRepositoryStatisticsCgBuilder() {
        super("ArtifactRegistryRepositoryStatistics");
    }

    /**
     * Number of images the repository holds, computed at read time. `null` for a repository holding packages. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryStatisticsCgBuilder imagesCount() {
        return $_field("imagesCount");
    }

    /**
     * Number of images the repository holds, computed at read time. `null` for a repository holding packages. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryStatisticsCgBuilder imagesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imagesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of packages the repository holds, computed at read time. `null` for a repository holding images. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryStatisticsCgBuilder packagesCount() {
        return $_field("packagesCount");
    }

    /**
     * Number of packages the repository holds, computed at read time. `null` for a repository holding images. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryRepositoryStatisticsCgBuilder packagesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
