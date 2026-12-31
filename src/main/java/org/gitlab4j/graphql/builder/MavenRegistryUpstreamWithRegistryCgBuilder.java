package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven virtual registry upstream and its relationship to the registry.
 */
public class MavenRegistryUpstreamWithRegistryCgBuilder extends CgTypeBuilder<MavenRegistryUpstreamWithRegistryCgBuilder> {

    public MavenRegistryUpstreamWithRegistryCgBuilder() {
        super("MavenRegistryUpstreamWithRegistry");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven registry associated with the registry upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder registry(Consumer<MavenRegistryCgBuilder> selection) {
        return $_field("registry", new MavenRegistryCgBuilder(), selection);
    }

    /**
     * Maven registry associated with the registry upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder registry(MavenRegistryCgBuilder selection) {
        return $_field("registry", selection);
    }

    /**
     * Maven registry associated with the registry upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder registry(Consumer<MavenRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registry", new MavenRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Maven registry associated with the registry upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenRegistryUpstreamWithRegistryCgBuilder registry(MavenRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registry", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
