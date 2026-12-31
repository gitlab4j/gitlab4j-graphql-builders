package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Group a Maven local upstream registry serves packages from.
 */
public class MavenLocalUpstreamTargetGroupCgBuilder extends CgTypeBuilder<MavenLocalUpstreamTargetGroupCgBuilder> {

    public MavenLocalUpstreamTargetGroupCgBuilder() {
        super("MavenLocalUpstreamTargetGroup");
    }

    /**
     * Full path of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamTargetGroupCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
