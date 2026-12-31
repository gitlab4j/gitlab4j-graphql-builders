package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Ancestor path of a given dependency.
 */
public class DependencyPathCgBuilder extends CgTypeBuilder<DependencyPathCgBuilder> {

    public DependencyPathCgBuilder() {
        super("DependencyPath");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyPathCgBuilder $_addAllFields() {
        $_field("isCyclic");
        return this;
    }

    /**
     * Indicates if the path is cyclic.
     */
    public DependencyPathCgBuilder isCyclic() {
        return $_field("isCyclic");
    }

    /**
     * Indicates if the path is cyclic.
     */
    public DependencyPathCgBuilder isCyclic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isCyclic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathCgBuilder path(Consumer<DependencyPathPartialCgBuilder> selection) {
        return $_field("path", new DependencyPathPartialCgBuilder(), selection);
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathCgBuilder path(DependencyPathPartialCgBuilder selection) {
        return $_field("path", selection);
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathCgBuilder path(Consumer<DependencyPathPartialCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new DependencyPathPartialCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the dependency.
     */
    public DependencyPathCgBuilder path(DependencyPathPartialCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
