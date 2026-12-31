package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents container virtual registry details
 */
public class ContainerRegistryDetailsCgBuilder extends CgTypeBuilder<ContainerRegistryDetailsCgBuilder> {

    public ContainerRegistryDetailsCgBuilder() {
        super("ContainerRegistryDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRegistryDetailsCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Description of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the virtual registry.
     */
    public ContainerRegistryDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of registry upstreams for the container virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryDetailsCgBuilder registryUpstreams(Consumer<ContainerRegistryUpstreamWithUpstreamCgBuilder> selection) {
        return $_field("registryUpstreams", new ContainerRegistryUpstreamWithUpstreamCgBuilder(), selection);
    }

    /**
     * List of registry upstreams for the container virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryDetailsCgBuilder registryUpstreams(ContainerRegistryUpstreamWithUpstreamCgBuilder selection) {
        return $_field("registryUpstreams", selection);
    }

    /**
     * List of registry upstreams for the container virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryDetailsCgBuilder registryUpstreams(Consumer<ContainerRegistryUpstreamWithUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", new ContainerRegistryUpstreamWithUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of registry upstreams for the container virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerRegistryDetailsCgBuilder registryUpstreams(ContainerRegistryUpstreamWithUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public ContainerRegistryDetailsCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public ContainerRegistryDetailsCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
