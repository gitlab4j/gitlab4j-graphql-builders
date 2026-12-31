package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven local upstream registry.
 */
public class MavenLocalUpstreamCgBuilder extends CgTypeBuilder<MavenLocalUpstreamCgBuilder> {

    public MavenLocalUpstreamCgBuilder() {
        super("MavenLocalUpstream");
    }

    /**
     * Time before the cache expires for the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the local upstream registry serves packages from. Null when the local upstream registry targets a project, or when the user cannot read the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localGroup(Consumer<MavenLocalUpstreamTargetGroupCgBuilder> selection) {
        return $_field("localGroup", new MavenLocalUpstreamTargetGroupCgBuilder(), selection);
    }

    /**
     * Group the local upstream registry serves packages from. Null when the local upstream registry targets a project, or when the user cannot read the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localGroup(MavenLocalUpstreamTargetGroupCgBuilder selection) {
        return $_field("localGroup", selection);
    }

    /**
     * Group the local upstream registry serves packages from. Null when the local upstream registry targets a project, or when the user cannot read the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localGroup(Consumer<MavenLocalUpstreamTargetGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localGroup", new MavenLocalUpstreamTargetGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group the local upstream registry serves packages from. Null when the local upstream registry targets a project, or when the user cannot read the group. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localGroup(MavenLocalUpstreamTargetGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localGroup", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the local upstream registry serves packages from. Null when the local upstream registry targets a group, or when the user cannot read the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localProject(Consumer<MavenLocalUpstreamTargetProjectCgBuilder> selection) {
        return $_field("localProject", new MavenLocalUpstreamTargetProjectCgBuilder(), selection);
    }

    /**
     * Project the local upstream registry serves packages from. Null when the local upstream registry targets a group, or when the user cannot read the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localProject(MavenLocalUpstreamTargetProjectCgBuilder selection) {
        return $_field("localProject", selection);
    }

    /**
     * Project the local upstream registry serves packages from. Null when the local upstream registry targets a group, or when the user cannot read the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localProject(Consumer<MavenLocalUpstreamTargetProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localProject", new MavenLocalUpstreamTargetProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the local upstream registry serves packages from. Null when the local upstream registry targets a group, or when the user cannot read the project. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder localProject(MavenLocalUpstreamTargetProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("localProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder metadataCacheValidityHours() {
        return $_field("metadataCacheValidityHours");
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder metadataCacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataCacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the local upstream registry. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenLocalUpstreamCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
