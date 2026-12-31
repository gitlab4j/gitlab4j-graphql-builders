package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents Maven virtual registry details
 */
public class MavenRegistryDetailsCgBuilder extends CgTypeBuilder<MavenRegistryDetailsCgBuilder> {

    public MavenRegistryDetailsCgBuilder() {
        super("MavenRegistryDetails");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MavenRegistryDetailsCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Description of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the virtual registry.
     */
    public MavenRegistryDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of registry upstreams for the Maven virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryDetailsCgBuilder registryUpstreams(Consumer<MavenRegistryUpstreamWithUpstreamCgBuilder> selection) {
        return $_field("registryUpstreams", new MavenRegistryUpstreamWithUpstreamCgBuilder(), selection);
    }

    /**
     * List of registry upstreams for the Maven virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryDetailsCgBuilder registryUpstreams(MavenRegistryUpstreamWithUpstreamCgBuilder selection) {
        return $_field("registryUpstreams", selection);
    }

    /**
     * List of registry upstreams for the Maven virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryDetailsCgBuilder registryUpstreams(Consumer<MavenRegistryUpstreamWithUpstreamCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", new MavenRegistryUpstreamWithUpstreamCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of registry upstreams for the Maven virtual registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenRegistryDetailsCgBuilder registryUpstreams(MavenRegistryUpstreamWithUpstreamCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public MavenRegistryDetailsCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public MavenRegistryDetailsCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
