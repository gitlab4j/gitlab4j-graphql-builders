package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a container virtual registry
 */
public class ContainerRegistryCgBuilder extends CgTypeBuilder<ContainerRegistryCgBuilder> {

    public ContainerRegistryCgBuilder() {
        super("ContainerRegistry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContainerRegistryCgBuilder $_addAllFields() {
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Description of the virtual registry.
     */
    public ContainerRegistryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the virtual registry.
     */
    public ContainerRegistryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the virtual registry.
     */
    public ContainerRegistryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the virtual registry.
     */
    public ContainerRegistryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the virtual registry.
     */
    public ContainerRegistryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the virtual registry.
     */
    public ContainerRegistryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public ContainerRegistryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the virtual registry was updated.
     */
    public ContainerRegistryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
