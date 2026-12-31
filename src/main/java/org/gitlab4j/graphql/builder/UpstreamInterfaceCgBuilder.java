package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UpstreamInterfaceCgBuilder extends CgTypeBuilder<UpstreamInterfaceCgBuilder> {

    public UpstreamInterfaceCgBuilder() {
        super("UpstreamInterface");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder registriesCount() {
        return $_field("registriesCount");
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder registriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public UpstreamInterfaceCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    public UpstreamInterfaceCgBuilder $_onContainerUpstream(Consumer<ContainerUpstreamCgBuilder> selection) {
        return $_on(new ContainerUpstreamCgBuilder(), selection);
    }

    public UpstreamInterfaceCgBuilder $_onContainerUpstream(ContainerUpstreamCgBuilder selection) {
        return $_on(selection);
    }

    public UpstreamInterfaceCgBuilder $_onContainerUpstreamDetails(Consumer<ContainerUpstreamDetailsCgBuilder> selection) {
        return $_on(new ContainerUpstreamDetailsCgBuilder(), selection);
    }

    public UpstreamInterfaceCgBuilder $_onContainerUpstreamDetails(ContainerUpstreamDetailsCgBuilder selection) {
        return $_on(selection);
    }

    public UpstreamInterfaceCgBuilder $_onMavenUpstream(Consumer<MavenUpstreamCgBuilder> selection) {
        return $_on(new MavenUpstreamCgBuilder(), selection);
    }

    public UpstreamInterfaceCgBuilder $_onMavenUpstream(MavenUpstreamCgBuilder selection) {
        return $_on(selection);
    }

    public UpstreamInterfaceCgBuilder $_onMavenUpstreamDetails(Consumer<MavenUpstreamDetailsCgBuilder> selection) {
        return $_on(new MavenUpstreamDetailsCgBuilder(), selection);
    }

    public UpstreamInterfaceCgBuilder $_onMavenUpstreamDetails(MavenUpstreamDetailsCgBuilder selection) {
        return $_on(selection);
    }
}
