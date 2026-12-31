package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes where code is deployed for a project organized by folder.
 */
public class NestedEnvironmentCgBuilder extends CgTypeBuilder<NestedEnvironmentCgBuilder> {

    public NestedEnvironmentCgBuilder() {
        super("NestedEnvironment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NestedEnvironmentCgBuilder $_addAllFields() {
        $_field("name");
        $_field("size");
        return this;
    }

    /**
     * Latest environment in the folder.
     */
    public NestedEnvironmentCgBuilder environment(Consumer<EnvironmentCgBuilder> selection) {
        return $_field("environment", new EnvironmentCgBuilder(), selection);
    }

    /**
     * Latest environment in the folder.
     */
    public NestedEnvironmentCgBuilder environment(EnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Latest environment in the folder.
     */
    public NestedEnvironmentCgBuilder environment(Consumer<EnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new EnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Latest environment in the folder.
     */
    public NestedEnvironmentCgBuilder environment(EnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the environment.
     */
    public NestedEnvironmentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the environment.
     */
    public NestedEnvironmentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of environments nested in the folder.
     */
    public NestedEnvironmentCgBuilder size() {
        return $_field("size");
    }

    /**
     * Number of environments nested in the folder.
     */
    public NestedEnvironmentCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}
