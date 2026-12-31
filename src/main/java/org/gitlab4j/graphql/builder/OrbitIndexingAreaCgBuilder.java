package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Indexing state of one Orbit area.
 */
public class OrbitIndexingAreaCgBuilder extends CgTypeBuilder<OrbitIndexingAreaCgBuilder> {

    public OrbitIndexingAreaCgBuilder() {
        super("OrbitIndexingArea");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitIndexingAreaCgBuilder $_addAllFields() {
        $_field("name");
        $_field("state");
        return this;
    }

    /**
     * Name of the area.
     */
    public OrbitIndexingAreaCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the area.
     */
    public OrbitIndexingAreaCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indexing state of the area.
     */
    public OrbitIndexingAreaCgBuilder state() {
        return $_field("state");
    }

    /**
     * Indexing state of the area.
     */
    public OrbitIndexingAreaCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }
}
