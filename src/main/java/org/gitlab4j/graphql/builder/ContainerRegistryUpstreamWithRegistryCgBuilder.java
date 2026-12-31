package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a container registry upstream and its registry.
 */
public class ContainerRegistryUpstreamWithRegistryCgBuilder extends CgTypeBuilder<ContainerRegistryUpstreamWithRegistryCgBuilder> {

    public ContainerRegistryUpstreamWithRegistryCgBuilder() {
        super("ContainerRegistryUpstreamWithRegistry");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container registry associated with the upstream registry. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder registry(Consumer<ContainerRegistryCgBuilder> selection) {
        return $_field("registry", new ContainerRegistryCgBuilder(), selection);
    }

    /**
     * Container registry associated with the upstream registry. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder registry(ContainerRegistryCgBuilder selection) {
        return $_field("registry", selection);
    }

    /**
     * Container registry associated with the upstream registry. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder registry(Consumer<ContainerRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registry", new ContainerRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container registry associated with the upstream registry. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerRegistryUpstreamWithRegistryCgBuilder registry(ContainerRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registry", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
