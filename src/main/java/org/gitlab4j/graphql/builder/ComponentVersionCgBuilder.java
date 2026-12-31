package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A software dependency version used by a project
 */
public class ComponentVersionCgBuilder extends CgTypeBuilder<ComponentVersionCgBuilder> {

    public ComponentVersionCgBuilder() {
        super("ComponentVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComponentVersionCgBuilder $_addAllFields() {
        $_field("id");
        $_field("version");
        return this;
    }

    /**
     * ID of the dependency version.
     */
    public ComponentVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the dependency version.
     */
    public ComponentVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public ComponentVersionCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency.
     */
    public ComponentVersionCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
