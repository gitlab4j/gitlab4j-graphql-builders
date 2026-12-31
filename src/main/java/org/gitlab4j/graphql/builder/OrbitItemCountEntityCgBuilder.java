package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of indexed items of one Orbit entity.
 */
public class OrbitItemCountEntityCgBuilder extends CgTypeBuilder<OrbitItemCountEntityCgBuilder> {

    public OrbitItemCountEntityCgBuilder() {
        super("OrbitItemCountEntity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitItemCountEntityCgBuilder $_addAllFields() {
        $_field("count");
        $_field("name");
        return this;
    }

    /**
     * Number of indexed items of the entity.
     */
    public OrbitItemCountEntityCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of indexed items of the entity.
     */
    public OrbitItemCountEntityCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the entity.
     */
    public OrbitItemCountEntityCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the entity.
     */
    public OrbitItemCountEntityCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
