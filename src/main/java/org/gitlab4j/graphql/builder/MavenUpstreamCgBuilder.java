package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a Maven upstream registry.
 */
public class MavenUpstreamCgBuilder extends CgTypeBuilder<MavenUpstreamCgBuilder> {

    public MavenUpstreamCgBuilder() {
        super("MavenUpstream");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 18.4: Status: Experiment.
     */
    public MavenUpstreamCgBuilder metadataCacheValidityHours() {
        return $_field("metadataCacheValidityHours");
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 18.4: Status: Experiment.
     */
    public MavenUpstreamCgBuilder metadataCacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataCacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenUpstreamCgBuilder registriesCount() {
        return $_field("registriesCount");
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenUpstreamCgBuilder registriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamCgBuilder rulesCount() {
        return $_field("rulesCount");
    }

    /**
     * Total number of rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamCgBuilder rulesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rulesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }
}
