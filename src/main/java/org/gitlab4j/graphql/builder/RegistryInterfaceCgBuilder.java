package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RegistryInterfaceCgBuilder extends CgTypeBuilder<RegistryInterfaceCgBuilder> {

    public RegistryInterfaceCgBuilder() {
        super("RegistryInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RegistryInterfaceCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Description of the virtual registry.
     */
    public RegistryInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the virtual registry.
     */
    public RegistryInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the virtual registry.
     */
    public RegistryInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the virtual registry.
     */
    public RegistryInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the virtual registry.
     */
    public RegistryInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the virtual registry.
     */
    public RegistryInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public RegistryInterfaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public RegistryInterfaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public RegistryInterfaceCgBuilder $_onContainerRegistry(Consumer<ContainerRegistryCgBuilder> selection) {
        return $_on(new ContainerRegistryCgBuilder(), selection);
    }

    public RegistryInterfaceCgBuilder $_onContainerRegistry(ContainerRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryInterfaceCgBuilder $_onContainerRegistryDetails(Consumer<ContainerRegistryDetailsCgBuilder> selection) {
        return $_on(new ContainerRegistryDetailsCgBuilder(), selection);
    }

    public RegistryInterfaceCgBuilder $_onContainerRegistryDetails(ContainerRegistryDetailsCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryInterfaceCgBuilder $_onMavenRegistry(Consumer<MavenRegistryCgBuilder> selection) {
        return $_on(new MavenRegistryCgBuilder(), selection);
    }

    public RegistryInterfaceCgBuilder $_onMavenRegistry(MavenRegistryCgBuilder selection) {
        return $_on(selection);
    }

    public RegistryInterfaceCgBuilder $_onMavenRegistryDetails(Consumer<MavenRegistryDetailsCgBuilder> selection) {
        return $_on(new MavenRegistryDetailsCgBuilder(), selection);
    }

    public RegistryInterfaceCgBuilder $_onMavenRegistryDetails(MavenRegistryDetailsCgBuilder selection) {
        return $_on(selection);
    }
}
