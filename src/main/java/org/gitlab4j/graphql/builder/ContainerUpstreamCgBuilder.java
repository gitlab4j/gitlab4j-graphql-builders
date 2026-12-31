package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a container upstream registry.
 */
public class ContainerUpstreamCgBuilder extends CgTypeBuilder<ContainerUpstreamCgBuilder> {

    public ContainerUpstreamCgBuilder() {
        super("ContainerUpstream");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder registriesCount() {
        return $_field("registriesCount");
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder registriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerUpstreamCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }
}
