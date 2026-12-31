package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a container virtual registry upstream and its relationship to the upstream.
 */
public class ContainerRegistryUpstreamWithUpstreamCgBuilder extends CgTypeBuilder<ContainerRegistryUpstreamWithUpstreamCgBuilder> {

    public ContainerRegistryUpstreamWithUpstreamCgBuilder() {
        super("ContainerRegistryUpstreamWithUpstream");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder upstream(Consumer<ContainerUpstreamCgBuilder> selection) {
        return $_field("upstream", new ContainerUpstreamCgBuilder(), selection);
    }

    /**
     * Container upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder upstream(ContainerUpstreamCgBuilder selection) {
        return $_field("upstream", selection);
    }

    /**
     * Container upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder upstream(Consumer<ContainerUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", new ContainerUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container upstream associated with the registry upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithUpstreamCgBuilder upstream(ContainerUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstream", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
