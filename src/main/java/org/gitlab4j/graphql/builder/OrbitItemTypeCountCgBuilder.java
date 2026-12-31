package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Number of indexed items of one Orbit item type.
 */
public class OrbitItemTypeCountCgBuilder extends CgTypeBuilder<OrbitItemTypeCountCgBuilder> {

    public OrbitItemTypeCountCgBuilder() {
        super("OrbitItemTypeCount");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrbitItemTypeCountCgBuilder $_addAllFields() {
        $_field("count");
        $_field("name");
        return this;
    }

    /**
     * Number of indexed items of the item type.
     */
    public OrbitItemTypeCountCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of indexed items of the item type.
     */
    public OrbitItemTypeCountCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the item type.
     */
    public OrbitItemTypeCountCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the item type.
     */
    public OrbitItemTypeCountCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
