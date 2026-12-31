package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A software dependency used by a project
 */
public class ComponentCgBuilder extends CgTypeBuilder<ComponentCgBuilder> {

    public ComponentCgBuilder() {
        super("Component");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComponentCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the dependency.
     */
    public ComponentCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency.
     */
    public ComponentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public ComponentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public ComponentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
