package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Project a Maven local upstream registry serves packages from.
 */
public class MavenLocalUpstreamTargetProjectCgBuilder extends CgTypeBuilder<MavenLocalUpstreamTargetProjectCgBuilder> {

    public MavenLocalUpstreamTargetProjectCgBuilder() {
        super("MavenLocalUpstreamTargetProject");
    }

    /**
     * Full path of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetProjectCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
