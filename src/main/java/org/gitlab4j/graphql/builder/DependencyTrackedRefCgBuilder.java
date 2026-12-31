package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Ref (branch or tag) where a software dependency appears.
 */
public class DependencyTrackedRefCgBuilder extends CgTypeBuilder<DependencyTrackedRefCgBuilder> {

    public DependencyTrackedRefCgBuilder() {
        super("DependencyTrackedRef");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyTrackedRefCgBuilder $_addAllFields() {
        $_field("id");
        $_field("isDefault");
        $_field("name");
        $_field("refType");
        return this;
    }

    /**
     * Global ID of the tracked ref.
     */
    public DependencyTrackedRefCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the tracked ref.
     */
    public DependencyTrackedRefCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the ref is the default branch.
     */
    public DependencyTrackedRefCgBuilder isDefault() {
        return $_field("isDefault");
    }

    /**
     * Indicates whether the ref is the default branch.
     */
    public DependencyTrackedRefCgBuilder isDefault(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isDefault", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the ref (branch or tag name).
     */
    public DependencyTrackedRefCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the ref (branch or tag name).
     */
    public DependencyTrackedRefCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the ref (branch or tag).
     */
    public DependencyTrackedRefCgBuilder refType() {
        return $_field("refType");
    }

    /**
     * Type of the ref (branch or tag).
     */
    public DependencyTrackedRefCgBuilder refType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
