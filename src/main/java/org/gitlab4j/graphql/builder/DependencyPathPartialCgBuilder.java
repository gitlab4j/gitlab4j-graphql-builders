package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Ancestor path partial of a given dependency.
 */
public class DependencyPathPartialCgBuilder extends CgTypeBuilder<DependencyPathPartialCgBuilder> {

    public DependencyPathPartialCgBuilder() {
        super("DependencyPathPartial");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyPathPartialCgBuilder $_addAllFields() {
        $_field("name");
        $_field("version");
        return this;
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathPartialCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathPartialCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public DependencyPathPartialCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency.
     */
    public DependencyPathPartialCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
