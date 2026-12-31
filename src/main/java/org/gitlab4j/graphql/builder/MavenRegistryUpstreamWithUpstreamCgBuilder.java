package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven virtual registry upstream and its relationship to the upstream.
 */
public class MavenRegistryUpstreamWithUpstreamCgBuilder extends CgTypeBuilder<MavenRegistryUpstreamWithUpstreamCgBuilder> {

    public MavenRegistryUpstreamWithUpstreamCgBuilder() {
        super("MavenRegistryUpstreamWithUpstream");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven remote or local upstream associated with the registry upstream. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder targetUpstream(Consumer<MavenTargetUpstreamCgBuilder> selection) {
        return $_field("targetUpstream", new MavenTargetUpstreamCgBuilder(), selection);
    }

    /**
     * Maven remote or local upstream associated with the registry upstream. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder targetUpstream(MavenTargetUpstreamCgBuilder selection) {
        return $_field("targetUpstream", selection);
    }

    /**
     * Maven remote or local upstream associated with the registry upstream. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder targetUpstream(Consumer<MavenTargetUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetUpstream", new MavenTargetUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven remote or local upstream associated with the registry upstream. Introduced in GitLab 19.5: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder targetUpstream(MavenTargetUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetUpstream", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder upstream(Consumer<MavenUpstreamCgBuilder> selection) {
        return $_field("upstream", new MavenUpstreamCgBuilder(), selection);
    }

    /**
     * Maven upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder upstream(MavenUpstreamCgBuilder selection) {
        return $_field("upstream", selection);
    }

    /**
     * Maven upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder upstream(Consumer<MavenUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", new MavenUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryUpstreamWithUpstreamCgBuilder upstream(MavenUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
