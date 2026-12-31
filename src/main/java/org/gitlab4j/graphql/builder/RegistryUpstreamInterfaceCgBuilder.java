package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RegistryUpstreamInterfaceCgBuilder extends CgTypeBuilder<RegistryUpstreamInterfaceCgBuilder> {

    public RegistryUpstreamInterfaceCgBuilder() {
        super("RegistryUpstreamInterface");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public RegistryUpstreamInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the registry upstream. Introduced in GitLab 18.2: Status: Experiment.
     */
    public RegistryUpstreamInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public RegistryUpstreamInterfaceCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the upstream registry in an ordered list. Introduced in GitLab 18.2: Status: Experiment.
     */
    public RegistryUpstreamInterfaceCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onContainerRegistryUpstreamWithRegistry(Consumer<ContainerRegistryUpstreamWithRegistryCgBuilder> selection) {
        return $_on(new ContainerRegistryUpstreamWithRegistryCgBuilder(), selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onContainerRegistryUpstreamWithRegistry(ContainerRegistryUpstreamWithRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onContainerRegistryUpstreamWithUpstream(Consumer<ContainerRegistryUpstreamWithUpstreamCgBuilder> selection) {
        return $_on(new ContainerRegistryUpstreamWithUpstreamCgBuilder(), selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onContainerRegistryUpstreamWithUpstream(ContainerRegistryUpstreamWithUpstreamCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onMavenRegistryUpstreamWithRegistry(Consumer<MavenRegistryUpstreamWithRegistryCgBuilder> selection) {
        return $_on(new MavenRegistryUpstreamWithRegistryCgBuilder(), selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onMavenRegistryUpstreamWithRegistry(MavenRegistryUpstreamWithRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onMavenRegistryUpstreamWithUpstream(Consumer<MavenRegistryUpstreamWithUpstreamCgBuilder> selection) {
        return $_on(new MavenRegistryUpstreamWithUpstreamCgBuilder(), selection);
    }

    public RegistryUpstreamInterfaceCgBuilder $_onMavenRegistryUpstreamWithUpstream(MavenRegistryUpstreamWithUpstreamCgBuilder selection) {
        return $_on(selection);
    }
}
