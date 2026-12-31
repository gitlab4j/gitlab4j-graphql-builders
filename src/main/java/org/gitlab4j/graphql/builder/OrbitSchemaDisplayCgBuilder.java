package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * How to draw nodes of a kind in the Orbit schema.
 */
public class OrbitSchemaDisplayCgBuilder extends CgTypeBuilder<OrbitSchemaDisplayCgBuilder> {

    public OrbitSchemaDisplayCgBuilder() {
        super("OrbitSchemaDisplay");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitSchemaDisplayCgBuilder $_addAllFields() {
        $_field("color");
        $_field("size");
        return this;
    }

    /**
     * Hex color of the node kind.
     */
    public OrbitSchemaDisplayCgBuilder color() {
        return $_field("color");
    }

    /**
     * Hex color of the node kind.
     */
    public OrbitSchemaDisplayCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative size of the node kind in a graph.
     */
    public OrbitSchemaDisplayCgBuilder size() {
        return $_field("size");
    }

    /**
     * Relative size of the node kind in a graph.
     */
    public OrbitSchemaDisplayCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
    }
}
